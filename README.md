# Campus Cafe Inventory

## 1. What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.

I predicted `7 5.0 -126`, then `Two` and `Three`, and the program printed exactly the same, so no line surprised me. I expected `5.0` because `d` is a decimal value, and I expected `-126` because 130 is more than a byte can store. The switch starts from case 2, and since there is no `break`, it falls like a waterfall into the next line and prints `Three` too.

## 2. What is the difference between the static variable totalProducts and the instance variable name?

A static variable like `totalProducts` is shared by all objects of the class, which means if object 1 changes the static variable, object 2 also gets the same changed value. An instance variable like `name` is a separate copy that is given to each object.

## 3. What does the copy constructor do, and why does changing p2.name not change p1.name?

The copy constructor makes a duplicate copy of an object with the same values. Both objects are separate entities that are not related to each other, so changing `p2.name` does not change `p1.name`.

## 4. Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?

Java forces us to write `(int)` because data can be lost when we convert a double to an int, so we need to define which type we want to convert to. When we typecast a double to an int, the value after the decimal is lost.
