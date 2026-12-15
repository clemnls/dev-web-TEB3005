window.addEventListener('load', () => {
    let selected = document.querySelectorAll('.filter-bar select');
    selected.forEach(select =>
        select.addEventListener('change', () => select.form.submit()));
});