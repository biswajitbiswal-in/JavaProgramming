# Java Notes: Type Conversion, Type Casting & Automatic Type Promotion

## 1. Type Conversion

**Definition:** Type conversion is the process of changing a value from
one data type to another.

Java supports two common forms:

1.  **Widening conversion** -- converting a smaller type into a wider
    type. It is generally automatic.
2.  **Narrowing conversion** -- converting a wider type into a smaller
    type. It requires explicit casting and may lose information.

### 1.1 Widening conversion (implicit)

Java performs this automatically when the conversion is allowed.

``` java
int number = 25;
double result = number;

System.out.println(result); // 25.0
```

The `int` value `25` is converted to the `double` value `25.0`.

Common widening paths include:

``` text
byte → short → int → long → float → double
                 ↑
                char
```

`char` can widen to `int`, `long`, `float`, or `double`. It does not
widen to `byte` or `short`.

### 1.2 Narrowing conversion (explicit)

**Definition:** Narrowing is converting a wider data type into a
narrower data type. We must write the target type in parentheses.

``` java
float value = 23.78f;
int number = (int) value;

System.out.println(number); // 23
```

`(int)` is the cast. The fractional part is discarded; this is not
rounding.

**General syntax:**

``` java
targetType variable = (targetType) value;
```

------------------------------------------------------------------------

## 2. Casting and Data Loss

Casting can change or lose information if the value does not fit in the
target type.

``` java
int a = 257;
byte b = (byte) a;

System.out.println(b); // 1
```

A Java `byte` has a range of `-128` to `127`. When narrowing an integer
to a byte, only the low 8 bits are retained. In this example, `257`
becomes `1`.

**Remember:** narrowing may change the value. Always check the target
type's range.

------------------------------------------------------------------------

## 3. Automatic Type Promotion in Expressions

**Definition:** Automatic type promotion is the rule by which Java
promotes certain operands to a wider numeric type while evaluating an
arithmetic expression.

### 3.1 `byte`, `short`, and `char` become `int`

In most arithmetic operations, operands of type `byte`, `short`, and
`char` are promoted to `int` before the operation.

``` java
byte a = 10;
byte b = 20;

int sum = a + b;
System.out.println(sum); // 30
```

Even though both variables are `byte`, `a + b` is evaluated as an `int`.

Therefore, this does not compile:

``` java
byte a = 10;
byte b = 20;

byte sum = a + b; // Compilation error
```

Use an explicit cast if you have checked that the result fits:

``` java
byte sum = (byte) (a + b);
```

### 3.2 Arithmetic promotion table

For ordinary binary numeric arithmetic, Java promotes operands according
to the following rules:

  -----------------------------------------------------------------------
Operand types                       Type used for the operation
  ----------------------------------- -----------------------------------
`byte`, `short`, `char` (alone or   `int`
mixed together)

If either operand is `long` (and    `long`
neither is `float`/`double`)

Otherwise, if either operand is     `float`
`float`

Otherwise, if either operand is     `double`
`double`
  -----------------------------------------------------------------------

The result of an arithmetic expression follows the promoted type.

### 3.3 Character promotion

A `char` stores a UTF-16 code unit. In arithmetic, it is promoted to an
integer value.

``` java
int n = 'A';
System.out.println(n); // 65
```

The character `'A'` has the numeric value `65`.

``` java
char ch = 'B';
int result = ch + 2;

System.out.println(result); // 68
```

`'B'` has the numeric value `66`; `66 + 2` gives `68`.

### 3.4 Integer division

When both operands are integers, division produces an integer result.
Any fractional part is discarded.

``` java
int answer = 45 / 97;
System.out.println(answer); // 0
```

This is important when a `char` is used in a division expression:
`int / char` is promoted to integer division.

To get a decimal result, make at least one operand `float` or `double`:

``` java
double answer = 45.0 / 97;
System.out.println(answer);
```

------------------------------------------------------------------------

## 4. Understanding the Expressions in the Practice Program

Consider these declarations:

``` java
byte b = 10;
char c = 'a';
short s = 12;
int i = 45;
float f = 4.5f;
double d = 0.123567;
```

And this expression:

``` java
double result = (f * b) + (i / c) + (d * s);
```

Evaluate each bracket separately:

  -----------------------------------------------------------------------
Expression              Promotion and           Result type
calculation
  ----------------------- ----------------------- -----------------------
`f * b`                 `b` is promoted to      `float`
`float`; `4.5f * 10` =  
`45.0`

`i / c`                 `c` is promoted to      `int`
`int`; `45 / 97` uses   
integer division and    
gives `0`

`d * s`                 `s` is promoted to      `double`
`double`;               
`0.123567 * 12` =       
`1.482804`
  -----------------------------------------------------------------------

Why is `'a'` equal to `97`? Its Unicode value is `97`.

Now Java combines the results:

``` java
double result = 45.0f + 0 + 1.482804;
```

The presence of a `double` makes the final arithmetic result a `double`.

**Final output (for the expression):**

``` text
45.0  0  1.482804
46.482804
```

The exact printed decimal representation can depend on floating-point
representation, but these values are what this example prints with the
given literals.

------------------------------------------------------------------------

## 5. Important Example: Byte Multiplication

``` java
byte a = 40;
byte b = 50;
byte c = 100;

int d = (a * b) / c;
System.out.println(d); // 20
```

Step by step:

1.  `a` and `b` are promoted to `int`.
2.  `40 * 50 = 2000`.
3.  `2000 / 100 = 20`.
4.  The result is an `int`, so it can be stored in `d`.

------------------------------------------------------------------------

## 6. Why Does `e = e + 8` Give an Error?

``` java
byte e = 5;
e = e + 8; // Compilation error
```

`e` is promoted to `int` during addition. Therefore, `e + 8` is an
`int`, and Java does not automatically put that `int` back into a
`byte`.

One possible correction is:

``` java
e = (byte) (e + 8);
```

For a constant expression, Java has a special rule that allows some
in-range `int` constants to be assigned to `byte`, `short`, or `char`.
However, `e + 8` is not a constant expression because it uses a
variable.

------------------------------------------------------------------------

## 7. Complete Corrected Program

``` java
public class basics.TypeConversion {
    public static void main(String[] args) {

        // Narrowing / type casting
        int num = (int) 23.78f;
        System.out.println(num); // 23

        // Narrowing: int to byte
        int a = 257;
        byte b = (byte) a;
        System.out.println(b); // 1

        // Arithmetic promotion: byte operands become int
        byte x = 40;
        byte y = 50;
        byte z = 100;

        int answer = (x * y) / z;
        System.out.println(answer); // 20

        // Character to integer conversion
        int n = 'A';
        System.out.println(n); // 65

        // Automatic promotion in a mixed expression
        byte p = 10;
        char ch = 'a';
        short s = 12;
        int i = 45;
        float f = 4.5f;
        double d = 0.123567;

        double result = (f * p) + (i / ch) + (d * s);

        System.out.println((f * p) + "  " + (i / ch) + "  " + (d * s));
        System.out.println(result);
    }
}
```

------------------------------------------------------------------------

## 8. Quick Revision

  -----------------------------------------------------------------------
Concept                             Remember
  ----------------------------------- -----------------------------------
Widening                            Smaller type to wider type; usually
automatic

Narrowing                           Wider type to narrower type;
explicit cast

`byte`, `short`, `char` in          Promoted to `int`
arithmetic

`int / int`                         Integer division; fractional part
is discarded

`float` in an expression            The operation is at least `float`,
unless a `double` is involved

`double` in an expression           The operation is `double`

`char` in arithmetic                Promoted to its numeric value
(`int`)

`byte = byte + int`                 Usually needs an explicit cast
-----------------------------------------------------------------------

## 9. Practice Questions

Try to predict the output before running each program.

**Q1.**

``` java
byte a = 20;
byte b = 30;
int c = a * b;
System.out.println(c);
```

**Q2.**

``` java
char ch = 'C';
int value = ch + 3;
System.out.println(value);
```

**Q3.**

``` java
int a = 10;
int b = 4;
System.out.println(a / b);
```

**Q4.**

``` java
double a = 10;
int b = 4;
System.out.println(a / b);
```

**Q5.** Why does this produce a compilation error?

``` java
short a = 10;
short b = 20;
short c = a + b;
```
