(function () {
    function $(s, root = document) { return root.querySelector(s) }
    function $all(s, root = document) { return Array.from(root.querySelectorAll(s)) }
    async function jget(url) { const r = await fetch(url, { credentials: 'same-origin' }); if (!r.ok) throw new Error('HTTP ' + r.status); return r.json() }
    async function jsend(url, method, body) { const r = await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, credentials: 'same-origin', body: JSON.stringify(body) }); if (!r.ok && r.status !== 204) throw new Error('HTTP ' + r.status); return r.status === 204 ? null : r.json() }
    const modalEl = $('#crudModal'); if (!modalEl) return; const modal = new bootstrap.Modal(modalEl); const form = $('#crudForm'); const titleEl = $('#crudTitle');

    const pageTable = $('table[data-endpoint]'); if (!pageTable) return; const endpoint = pageTable.dataset.endpoint; const entity = pageTable.dataset.entity;

    const HEADERS = {
        bookings: ['bookingId', 'code', 'scheduleId', 'movieId', 'studioId', 'totalAmount', 'id_user'],
        users: ['userId', 'userName', 'userEmail', 'userRole'],
        movies: ['movieId', 'movieName', 'movieGenre', 'movieDuration', 'movieAgeRating', 'movieDirector'],
        studios: ['studioId', 'studioName'],
        seats: ['seatId', 'studioId', 'seatLabel', 'colNumber', 'isDisabled'],
        showtimes: ['scheduleId', 'movieId', 'studioId', 'date', 'time', 'price']
    };

    const FORMS = {
        movies: [
            { name: 'movieName', label: 'Name' }, { name: 'movieGenre', label: 'Genre' }, { name: 'movieDuration', label: 'Duration (min)', type: 'number' },
            { name: 'movieAgeRating', label: 'Age Rating' }, { name: 'movieDirector', label: 'Director' }, { name: 'movieDescription', label: 'Description', type: 'textarea' },
            { name: 'moviePoster', label: 'Poster URL' }
        ],
        studios: [{ name: 'studioName', label: 'Name' }],
        seats: [{ name: 'studioId', label: 'Studio ID', type: 'number' }, { name: 'seatLabel', label: 'Row' }, { name: 'colNumber', label: 'Column', type: 'number' }, { name: 'isDisabled', label: 'Disabled', type: 'checkbox' }],
        showtimes: [{ name: 'movieId', label: 'Movie ID', type: 'number' }, { name: 'studioId', label: 'Studio ID', type: 'number' }, { name: 'date', label: 'Date (YYYY-MM-DD)' }, { name: 'time', label: 'Time (HH:mm)' }, { name: 'price', label: 'Price', type: 'number' }]
    };

    function headerFor(entity) { return HEADERS[entity] || [] }
    function buildHead() { const tr = $('#thead', pageTable); tr.innerHTML = ''; headerFor(entity).concat(['_actions']).forEach(h => { const th = document.createElement('th'); th.textContent = h.replace(/^_/, ''); tr.appendChild(th) }); }

    function normKeys(row) {
        const map = {
            bookingId: ['bookingId', 'id', 'booking_id'], code: ['code'], scheduleId: ['scheduleId', 'schedule_id'], movieId: ['movieId', 'movie_id'],
            studioId: ['studioId', 'studio_id'], totalAmount: ['total', 'totalAmount', 'total_amount'], id_user: ['id_user', 'userId', 'user_id'],
            userId: ['userId', 'id_user', 'user_id'], userName: ['userName', 'user_name', 'name'], userEmail: ['userEmail', 'email'], userRole: ['userRole', 'role'],
            movieName: ['movieName', 'movie_name', 'title'], movieGenre: ['movieGenre', 'movie_genre', 'genre'], movieDuration: ['movieDuration', 'movie_duration', 'duration'],
            movieAgeRating: ['movieAgeRating', 'movie_age_rating', 'age'], movieDirector: ['movieDirector', 'movie_director', 'director'], moviePoster: ['moviePoster', 'poster', 'poster_url'], movieDescription: ['movieDescription', 'movie_description', 'description'],
            studioName: ['studioName', 'studio_name', 'name'],
            seatId: ['seatId', 'seat_id', 'id'], seatLabel: ['seatLabel', 'seat_label', 'row'], colNumber: ['colNumber', 'col_number', 'col'], isDisabled: ['isDisabled', 'is_disabled'],
            date: ['date', 'scheduleDate'], time: ['time', 'scheduleTime']
        };
        const out = {}; Object.keys(map).forEach(k => { for (const cand of map[k]) { if (row[cand] !== undefined && row[cand] !== null) { out[k] = row[cand]; break; } } }); return out;
    }

    function rowHtml(r) { const tr = document.createElement('tr'); const data = normKeys(r); headerFor(entity).forEach(k => { const td = document.createElement('td'); td.textContent = (data[k] ?? ''); tr.appendChild(td) }); const act = document.createElement('td'); act.innerHTML = `<div class="btn-group btn-group-sm">${FORMS[entity] ? `<button class="btn btn-outline-primary" data-role="edit">Edit</button>` : ''}${FORMS[entity] ? `<button class="btn btn-outline-danger" data-role="del">Hapus</button>` : ''}</div>`; tr.appendChild(act); tr.dataset.raw = JSON.stringify(data); return tr; }

    async function reload() { const tbody = $('#tbody', pageTable); tbody.innerHTML = '<tr><td colspan="99">Loading...</td></tr>'; try { const rows = await jget(endpoint); tbody.innerHTML = ''; rows.forEach(r => tbody.appendChild(rowHtml(r))); attachRowEvents(); } catch (e) { tbody.innerHTML = `<tr><td colspan="99">Gagal memuat: ${e.message}</td></tr>`; } }

    function buildForm(entity, data) { form.innerHTML = ''; (FORMS[entity] || []).forEach(f => { const col = document.createElement('div'); col.className = 'col-md-6'; let ctrl = ''; const val = data?.[f.name]; if (f.type === 'textarea') { ctrl = `<label class="form-label">${f.label}</label><textarea class="form-control" name="${f.name}">${val ?? ''}</textarea>`; } else if (f.type === 'checkbox') { ctrl = `<div class="form-check mt-4"><input class="form-check-input" type="checkbox" name="${f.name}" ${val ? 'checked' : ''}><label class="form-check-label">${f.label}</label></div>`; } else { ctrl = `<label class="form-label">${f.label}</label><input class="form-control" name="${f.name}" ${f.type ? `type="${f.type}"` : ''} value="${val ?? ''}">`; } col.innerHTML = ctrl; form.appendChild(col); }); }

    function collectForm() { const o = {}; $all('[name]', form).forEach(el => { if (el.type === 'checkbox') { o[el.name] = el.checked; } else { o[el.name] = el.value?.trim(); } }); return o; }

    function attachRowEvents() {
        $all('button[data-role="edit"]', pageTable).forEach(btn => { btn.addEventListener('click', () => { const data = JSON.parse(btn.closest('tr').dataset.raw || '{}'); titleEl.textContent = 'Edit ' + entity.slice(0, -1); buildForm(entity, data); modalEl.dataset.mode = 'edit'; modalEl.dataset.id = (data.scheduleId || data.movieId || data.studioId || data.seatId || data.userId || data.bookingId); modal.show(); }); });
        $all('button[data-role="del"]', pageTable).forEach(btn => { btn.addEventListener('click', async () => { const data = JSON.parse(btn.closest('tr').dataset.raw || '{}'); if (!confirm('Hapus item ini?')) return; const id = (data.scheduleId || data.movieId || data.studioId || data.seatId); const url = endpoint + "/" + id; await jsend(url, 'DELETE'); reload(); }); });
    }

    // Create
    const createBtn = $('[data-role="btn-create"]'); if (createBtn) { createBtn.addEventListener('click', () => { titleEl.textContent = 'Tambah ' + entity.slice(0, -1); buildForm(entity, {}); modalEl.dataset.mode = 'create'; modalEl.dataset.id = ''; modal.show(); }); }

    // Save
    $('[data-role="btn-save"]').addEventListener('click', async () => {
        const body = collectForm(); const mode = modalEl.dataset.mode; const id = modalEl.dataset.id; let m = 'POST', url = endpoint; if (mode === 'edit') { m = 'PUT'; url = endpoint + '/' + id; }
        try { await jsend(url, m, body); modal.hide(); reload(); } catch (e) { alert('Gagal menyimpan: ' + e.message); }
    });

    buildHead(); reload();
})();