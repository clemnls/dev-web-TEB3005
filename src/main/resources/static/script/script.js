document.querySelectorAll('.carousel').forEach(carousel => {

    const view = carousel.querySelector('.cards-view');
    const line = carousel.querySelector('.cards');
    const previousButton = carousel.querySelector('.previous');
    const nextButton = carousel.querySelector('.next');

    let currentPosition = 0;

    function updateCarousel() {

        const cards = line.children;

        if (cards.length === 0) {
            previousButton.disabled = true;
            nextButton.disabled = true;
            return;
        }

        const gap = parseFloat(getComputedStyle(line).columnGap) || 0;

        const cardWidth = cards[0].offsetWidth;
        const step = cardWidth + gap;

        const visibleCards = Math.max(
            1,
            Math.round((view.clientWidth + gap) / step)
        );

        const maxPosition = Math.max(0, cards.length - visibleCards);

        currentPosition = Math.min(
            Math.max(currentPosition, 0),
            maxPosition
        );

        line.style.transform =
            `translateX(${-currentPosition * step}px)`;

        previousButton.disabled = currentPosition === 0;
        nextButton.disabled = currentPosition >= maxPosition;
    }

    carousel.addEventListener('click', event => {

        const button = event.target.closest('[data-dir]');

        if (!button) return;

        currentPosition += Number(button.dataset.dir);

        updateCarousel();
    });

    window.addEventListener('resize', updateCarousel);

    updateCarousel();

});

/**
 * Updates the product quantity based on the given quantity.
 * @param {number} quantity - The quantity to change the product quantity by - default 1
 */
document.addEventListener('DOMContentLoaded', () => {
    const input = document.getElementById('quantity');
    const minus = document.querySelector('.qty-minus');
    const plus = document.querySelector('.qty-plus');

    if (!input || !minus || !plus) return;

    minus.addEventListener('click', () => {
        input.value = Math.max(1, (Number(input.value) || 1) - 1);
    });

    plus.addEventListener('click', () => {
        input.value = (Number(input.value) || 1) + 1;
    });
});

document.getElementById('add-to-cart')?.addEventListener('submit', event => {
    event.preventDefault();

    const form = event.currentTarget;
    const ref = form.querySelector('input[name="bikeRef"]:checked, input[name="accessoryRef"]').value;
    const quantity = form.querySelector('input[name="quantity"]').value;
    const message = document.getElementById('cart-message');

    fetch(`${form.action}/${encodeURIComponent(ref)}/${quantity}`, {
        method: 'POST',
        body: new URLSearchParams(new FormData(form))
    })
        .then(r => message.textContent = r.ok ? '✔ success' : '✖ error')
        .catch(() => message.textContent = '✖ error');
});
