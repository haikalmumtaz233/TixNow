// ===== Sticky CTA stuck-state toggle =====
(function () {
    const bar = document.querySelector('.sticky-cta-bar');
    if (!bar) return;

    const check = () => {
        const bottom = Math.round(bar.getBoundingClientRect().bottom);
        const stuck = bottom >= (window.innerHeight - 1);
        bar.classList.toggle('stuck', stuck);
    };

    check();
    window.addEventListener('scroll', check, { passive: true });
    window.addEventListener('resize', check);
})();

// ===== Auth: helpers =====
(function () {
    function $(sel, root = document) { return root.querySelector(sel); }
    function toast(msg) { alert(msg); }
    async function postJson(url, payload) {
        const res = await fetch(url, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload),
            credentials: 'same-origin'
        });
        if (!res.ok) {
            const txt = await res.text().catch(() => '');
            throw new Error(txt || ('HTTP ' + res.status));
        }
        return res.status === 204 ? null : res.json();
    }
    function pathEndsWith(p) { return window.location.pathname.replace(/\/+$/, '').endsWith(p); }

    // ===== Auth: navbar state (single button) =====
    (async function () {
        const wrap = document.querySelector('.navbar .d-flex.align-items-center.gap-2');
        if (!wrap) return;

        // pilih HANYA anchor login, jangan sentuh #themeToggle
        let authLink = wrap.querySelector('a.btn[href$="/login"], a.btn[href*="/login"]');
        if (!authLink) {
            // kalau tidak ketemu, jangan apa-apa (hindari mengubah tombol lain)
            return;
        }

        try {
            const res = await fetch('/auth/me', { credentials: 'same-origin' });
            if (res.ok) {
                authLink.textContent = 'Log out';
                authLink.classList.remove('btn-primary');
                authLink.classList.add('btn-danger');
                authLink.removeAttribute('href');
                authLink.onclick = async (e) => {
                    e.preventDefault();
                    authLink.disabled = true;
                    try {
                        const out = await fetch('/auth/logout', { method: 'POST', credentials: 'same-origin' });
                        if (!out.ok && out.status !== 204) throw new Error('HTTP ' + out.status);
                    } catch (_) { }
                    window.location.href = '/login';
                };
            } else {
                authLink.textContent = 'Log in';
                authLink.classList.remove('btn-danger');
                authLink.classList.add('btn-primary');
                authLink.setAttribute('href', '/login');
                authLink.onclick = null;
            }
        } catch (_) {
            authLink.textContent = 'Log in';
            authLink.classList.remove('btn-danger');
            authLink.classList.add('btn-primary');
            authLink.setAttribute('href', '/login');
            authLink.onclick = null;
        }
    })();

    // ===== Auth: login =====
    (function () {
        const form = $('.auth-form');
        if (!form) return;
        const isLogin = pathEndsWith('/login') || $('.auth-tab.active span')?.textContent?.toUpperCase() === 'LOGIN';
        if (!isLogin) return;

        const btn = form.querySelector('.auth-btn');
        if (!btn) return;

        btn.addEventListener('click', async () => {
            const email = form.querySelector('input[type="email"]')?.value?.trim();
            const password = form.querySelector('input[type="password"]')?.value || '';
            if (!email || !password) { toast('Email & password wajib diisi'); return; }
            try {
                await postJson('/auth/login', { userEmail: email, password });
                window.location.href = '/';
            } catch (e) {
                toast('Login gagal: ' + e.message);
            }
        });
    })();

    // ===== Auth: register =====
    (function () {
        const form = $('.auth-form');
        if (!form) return;
        const isRegister = pathEndsWith('/register') || $('.auth-tab.active span')?.textContent?.toUpperCase() === 'REGISTER';
        if (!isRegister) return;

        const btn = form.querySelector('.auth-btn');
        if (!btn) return;

        btn.addEventListener('click', async () => {
            const name = form.querySelector('input[type="text"]')?.value?.trim();
            const email = form.querySelector('input[type="email"]')?.value?.trim();
            const pwInputs = form.querySelectorAll('input[type="password"]');
            const pass = pwInputs[0]?.value || '';
            const pass2 = pwInputs[1]?.value || '';

            if (!name || !email || !pass || !pass2) { toast('Semua field wajib diisi'); return; }
            if (pass !== pass2) { toast('Konfirmasi password tidak sama'); return; }

            try {
                await postJson('/auth/register', { userName: name, userEmail: email, password: pass });
                window.location.href = '/';
            } catch (e) {
                toast('Register gagal: ' + e.message);
            }
        });
    })();
})();
