document.addEventListener('DOMContentLoaded', () => {
  const editModal = document.getElementById('editModalShowtime');
  if (!editModal) return;

  console.log("✅ Showtime edit modal listener active");

  editModal.addEventListener('show.bs.modal', e => {
    const button = e.relatedTarget;
    const id = button.getAttribute('data-id');
    const date = button.getAttribute('data-date');
    const time = button.getAttribute('data-time');
    const price = button.getAttribute('data-price');

    // isi form
    editModal.querySelector('#editDate').value = date;
    editModal.querySelector('#editTime').value = time;
    editModal.querySelector('#editPrice').value = price;

    // set action ke endpoint yang benar
    const form = editModal.querySelector('form');
    form.action = `/dashboard/showtimes/update/${id}`;
    console.log("🔗 Form action set to:", form.action);
  });

  // log saat submit
  const form = document.getElementById('editFormShowtime');
  form.addEventListener('submit', e => {
    console.log("🟢 Submitting to:", e.target.action);
  });
});
