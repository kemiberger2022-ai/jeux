const canvas = document.getElementById("gameCanvas");
const ctx = canvas.getContext("2d");

// Ange
const angel = {
  x: 50,
  y: 200,
  width: 40,
  height: 40,
  dy: 0
};

// Sorts
const spells = [];
let spellSpeed = 4;

// Contrôles
document.addEventListener("keydown", e => {
  if (e.code === "ArrowUp") angel.dy = -5;
  if (e.code === "ArrowDown") angel.dy = 5;
});
document.addEventListener("keyup", e => {
  if (e.code === "ArrowUp" || e.code === "ArrowDown") angel.dy = 0;
});

// Générer des sorts
function spawnSpell() {
  const size = 20 + Math.random() * 20;
  spells.push({
    x: canvas.width,
    y: Math.random() * (canvas.height - size),
    width: size,
    height: size
  });
}
setInterval(spawnSpell, 1500);

let gameOver = false;

function drawAngel() {
  ctx.fillStyle = "gold";
  ctx.fillRect(angel.x, angel.y, angel.width, angel.height);
  ctx.fillStyle = "white";
  ctx.beginPath();
  ctx.arc(angel.x + 20, angel.y - 10, 20, 0, Math.PI * 2);
  ctx.fill();
}

function drawSpells() {
  ctx.fillStyle = "purple";
  spells.forEach(spell => {
    ctx.fillRect(spell.x, spell.y, spell.width, spell.height);
  });
}

function update() {
  if (gameOver) return;

  ctx.clearRect(0, 0, canvas.width, canvas.height);

  // Déplacer l'ange
  angel.y += angel.dy;
  if (angel.y < 0) angel.y = 0;
  if (angel.y + angel.height > canvas.height) angel.y = canvas.height - angel.height;

  // Déplacer les sorts
  spells.forEach(spell => {
    spell.x -= spellSpeed;
  });

  // Collision
  spells.forEach(spell => {
    if (
      angel.x < spell.x + spell.width &&
      angel.x + angel.width > spell.x &&
      angel.y < spell.y + spell.height &&
      angel.y + angel.height > spell.y
    ) {
      gameOver = true;
    }
  });

  drawAngel();
  drawSpells();

  if (gameOver) {
    ctx.fillStyle = "red";
    ctx.font = "40px Arial";
    ctx.fillText("Game Over !", canvas.width / 2 - 100, canvas.height / 2);
  } else {
    requestAnimationFrame(update);
  }
}

update();
