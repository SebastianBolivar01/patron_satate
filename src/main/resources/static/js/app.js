const skillsContainer = document.getElementById('skills-container');
let skillsData = [];

// Icons for skills
const icons = {
    'fireball': '🔥',
    'teleport': '⚡',
    'shield': '🛡️'
};

async function fetchSkills() {
    try {
        const response = await fetch('/api/skills');
        const data = await response.json();
        renderSkills(data);
    } catch (err) {
        console.error('Error fetching skills:', err);
    }
}

function renderSkills(skills) {
    skillsContainer.innerHTML = '';
    skills.forEach(skill => {
        const card = document.createElement('div');
        card.className = `skill-card ${skill.state}`;
        card.id = `skill-${skill.id}`;
        
        let progressPercent = 0;
        let timerText = '';
        
        if (skill.state === 'CASTING') {
            progressPercent = (skill.timeRemaining / skill.castingTime) * 100;
            timerText = (skill.timeRemaining / 1000).toFixed(1) + 's';
        } else if (skill.state === 'COOLDOWN') {
            progressPercent = (skill.timeRemaining / skill.cooldownTime) * 100;
            timerText = (skill.timeRemaining / 1000).toFixed(1) + 's';
        }

        card.innerHTML = `
            <div class="skill-icon-container">
                ${icons[skill.id] || '✨'}
            </div>
            <div class="skill-info">
                <span class="state-badge">${skill.state}</span>
                <h3>${skill.name}</h3>
            </div>
            <div class="progress-container">
                <div class="progress-bar" style="width: ${progressPercent}%"></div>
            </div>
            <div class="timer-text">${timerText}</div>
            <div class="actions">
                <button class="btn-use" onclick="useSkill('${skill.id}')" ${skill.state !== 'READY' ? 'disabled' : ''}>
                    USAR
                </button>
                <button class="btn-toggle" onclick="toggleSkill('${skill.id}')">
                    ${skill.state === 'DISABLED' ? 'HABILITAR' : 'BLOQUEAR'}
                </button>
            </div>
        `;
        skillsContainer.appendChild(card);
    });
}

function updateSkillUI(skills) {
    skills.forEach(skill => {
        const card = document.getElementById(`skill-${skill.id}`);
        if (!card) return;

        // Update classes if state changed
        if (!card.classList.contains(skill.state)) {
            card.className = `skill-card ${skill.state}`;
            // Update buttons
            const useBtn = card.querySelector('.btn-use');
            useBtn.disabled = skill.state !== 'READY';
            const toggleBtn = card.querySelector('.btn-toggle');
            toggleBtn.textContent = skill.state === 'DISABLED' ? 'HABILITAR' : 'BLOQUEAR';
            const badge = card.querySelector('.state-badge');
            badge.textContent = skill.state;
        }

        // Update progress bar and timer
        const progressBar = card.querySelector('.progress-bar');
        const timerTextEl = card.querySelector('.timer-text');
        
        let progressPercent = 0;
        let timerText = '';
        
        if (skill.state === 'CASTING') {
            progressPercent = (skill.timeRemaining / skill.castingTime) * 100;
            timerText = (skill.timeRemaining / 1000).toFixed(1) + 's';
        } else if (skill.state === 'COOLDOWN') {
            progressPercent = (skill.timeRemaining / skill.cooldownTime) * 100;
            timerText = (skill.timeRemaining / 1000).toFixed(1) + 's';
        }

        progressBar.style.width = `${progressPercent}%`;
        timerTextEl.textContent = timerText;
    });
}

async function useSkill(id) {
    try {
        await fetch(`/api/skills/${id}/use`, { method: 'POST' });
    } catch (err) {
        console.error('Error using skill:', err);
    }
}

async function toggleSkill(id) {
    try {
        await fetch(`/api/skills/${id}/toggle`, { method: 'POST' });
    } catch (err) {
        console.error('Error toggling skill:', err);
    }
}

// Initial fetch
fetchSkills();

// SSE listener
const eventSource = new EventSource('/api/skills/stream');
eventSource.onmessage = (event) => {
    const data = JSON.parse(event.data);
    if (document.querySelectorAll('.skill-card').length === 0) {
        renderSkills(data);
    } else {
        updateSkillUI(data);
    }
};

eventSource.onerror = (err) => {
    console.error('SSE connection lost, retrying...', err);
};
