const recommendations = {
    Dosa: ['Sambar', 'Chutney', 'Idli'],
    Idli: ['Sambar', 'Chutney', 'Dosa'],
    Appam: ['Stew', 'Egg Curry'],
    Poori: ['Potato Masala', 'Chana Masala'],
    Pongal: ['Sambar', 'Coconut Chutney'],
    Upma: ['Chutney', 'Curd'],
    Salad: ['Raita', 'Dressing'],
    Chappathi: ['Vegetable Kurma', 'Dal']
};

function showRecommendations(selectedDish) {
    const recommendedDishes = recommendations[selectedDish];
    const recommendedDishesContainer = document.getElementById('recommended-dishes');
    
    // Clear previous recommendations
    recommendedDishesContainer.innerHTML = '';

    // Populate recommendations
    recommendedDishes.forEach(dish => {
        const dishCard = document.createElement('div');
        dishCard.className = 'receipe-card';
        dishCard.innerHTML = `<h2>${dish}</h2>`;
        recommendedDishesContainer.appendChild(dishCard);
    });

    // Show recommendation section
    document.getElementById('recommendation-section').style.display = 'block';
}
