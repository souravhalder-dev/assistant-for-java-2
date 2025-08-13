// problem -1

function totalFine(fare) {
  // You have to write your code here
  if (typeof fare !== "number" || fare <= 0) {
    return "Invalid";
  }
  let totalF = fare + fare * (20 / 100) + 30;
  return totalF;
}

// problem - 2;

function onlyCharacter(str) {
  // You have to write your code here
  let se = [];
  let strin = str;
  if (typeof strin !== "string") {
    return "Invalid";
  }
  for (const s of strin) {
    if (s !== " ") {
      se.push(s);
    }
  }
  return se.join("").toUpperCase();
}

// problem - 3;

function bestTeam(player1, player2) {
  // You have to write your code here
  let play1 = player1;
  let re1 = play1.foul + play1.cardY + play1.cardR;

  let play2 = player2;
  let re2 = play2.foul + play2.cardY + play2.cardR;
  if (typeof obj !== "object") {
    return "Invalid";
  }
  if (re1 < re2) {
    return player1.name;
  } else if (re2 < re1) {
    return player2.name;
  } else if (re1 === re2) {
    return "Tie";
  }
}

// problem - 4;
function isSame(arr1, arr2) {
  // You have to write your code here

  if (!Array.isArray(arr1) || !Array.isArray(arr2)) {
    return "Invalid";
  }

  if (arr1.length !== arr2.length) {
    return false;
  }

  for (let i = 0; i < arr1.length; i++) {
    if (arr1[i] !== arr2[i]) {
      return false;
    }
  }

  return true;
}

// problem - 5;

function resultReport(marks) {
  // You have to write your code here

  let fail = [];
  let pass = [];
  let to = 0;
  let total2 = 0;
  if (!Array.isArray(marks)) {
    return "Invalid";
  }

  for (const m of marks) {
    to = to + m;

    if (m < 40) {
      fail.push(m);
    } else if (m > 40) {
      pass.push(m);
    }
  }
  total2 = to / marks.length;
  let roundedNum1 = Math.round(total2);
  let result = {
    finalScore: roundedNum1,
    pass: pass.length,
    fail: fail.length,
  };
  return result;
}
