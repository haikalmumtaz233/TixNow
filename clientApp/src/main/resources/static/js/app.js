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
