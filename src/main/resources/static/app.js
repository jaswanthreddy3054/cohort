document.addEventListener('DOMContentLoaded', () => {
    const contentDiv = document.getElementById('content');

    // Example: Load cohort data dynamically
    fetch('/api/cohorts')
        .then(response => response.json())
        .then(data => {
            contentDiv.innerHTML = '<h2 class="text-xl font-semibold">Cohorts</h2>';
            const list = document.createElement('ul');
            list.className = 'list-disc pl-5';

            data.forEach(cohort => {
                const listItem = document.createElement('li');
                listItem.textContent = `${cohort.cohortCode} - ${cohort.coachName}`;
                list.appendChild(listItem);
            });

            contentDiv.appendChild(list);
        })
        .catch(error => {
            contentDiv.innerHTML = '<p class="text-red-500">Failed to load cohorts.</p>';
            console.error('Error fetching cohorts:', error);
        });
});