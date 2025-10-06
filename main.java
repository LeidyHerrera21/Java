var feature =  Runtime.version().feature();
IO.println("Hello, Java ");

String name = "Leidy";
IO.println(name);

var age = 18;
IO.println(age);

// float, long, byte

boolean myBoolean = true;
myBoolean = false;
IO.println(myBoolean);

char myChar = 'a';
IO.println(myChar);

//variables y constantes
//aritmetico

var a = 5;
var b = 3;
IO.println(a + b);
IO.println(a - b);
IO.println(a * b);
IO.println(a / b);
IO.println(a % b);

double a = 5;
var b = 3;
IO.println(a + b);
IO.println(a - b);
IO.println(a * b);
IO.println(a / b);
IO.println(a % b);

//asignacion

a = b;
IO.println(a);

a = b * 2;
IO.println(a);

a += 1;
IO.println(a);

//comparacion relacionales

var a = 5;
var b = 3;
IO.println(a == b);
IO.println(a == 0);

IO.println(a != b);
IO.println(a > b);
IO.println(a >= b);
IO.println(a < b);
IO.println(a <= b);

// operadores logicos
// y (and)

IO.println(true && true);
IO.println(true && false);
IO.println(false && true);
IO.println(false && false);

IO.println(3 > 2 && 5 == 2);

// o (or)

IO.println(true || true);
IO.println(true  || false);
IO.println(false || true);
IO.println(false || false);

IO.println( 3 > 2 || 5 == 2);

// o (or)

IO.println(true || true);
IO.println(true  || false);
IO.println(false || true);
IO.println(false || false);

IO.println( 3 > 2 || 5 == 2);

//No (not)

IO.println(!true);
IO.println(!false);

IO.println( ! (3 > 2) || 5 == 2);

//operadores unarios 

double a = 5;
var b = 3;

IO.println(+b);
IO.println(-b);
IO.println(++b);
IO.println(b++);
IO.println(b);
IO.println(--b);
IO.println(b--);
IO.println(b);

b++;
IO.println(b);


