const display = document.getElementById("display");

let first = "";
let op = "";
let second = "";
let done = false;

// 지금까지 누른 것을 화면에 보여줌
function show(){
  if (first === ""){
    display.innerText = "0";
  }else {
    display.innerText = `${first} ${op} ${second}`;
  }
}

// 숫자버튼
function pressNum(n){
  if(done){
    first = "";
    done = false;
  }
  if (op === ""){
    first += n;
  }else {
    second += n;
  }
  show();
}

// 소수점 버튼 : 이미 점이 있으면 무시
function pressDot(){
  if (op === ""){
    if (first === "") first = "0";
    if (!first.includes(".")) first += ".";
  } else{
    if (second === "") second = "0";
    if (!second.includes(".")) second += ".";
  }
  show();
}

// 연산자 버튼
function pressOp(o) {
  if (first === "") return;
  done = false;
  op = o;
  show();
}

// = 버튼 : 서버에 계산을 맡긴다
async function pressEqual(){
  if (first === "" || op === "" || second === "") return;

  const res = await fetch("/api.calc", {
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify({a: Number(first), b: Number(second), op}),    // 글자 -> 숫자
  });

  if(!res.ok){
    const err = await res.json();     // 서버의 ErrorResponse {status, message}
    display.innerText = err.message;  // 예: "0으로 나눌 수 없습니다."
    pressClearkeepMessage();
    return;
  }


const data = await res.json();        // {result: 10}
const result = Math.round(data.result * 1000000) / 1000000;   // 0.30000000000004 같은 오차 정리
display.innerText = result;
first = "" + result;    // 결과를 앞 숫자로 두면 이어서 계속 계산 가능
op = "";
second = "";
done = true;
}

// 에러 메시지는 화면에 남기고, 입력값만 초기화
function pressClearKeepMessage(){
  first = "";
  op = "";
  second = "";
  done = false;
}

show();