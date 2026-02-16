public class First{

// Private variables
private String name; private String Reg; private int age;

//CONSTRUCTOR
First(){
name="Laiba Khalid"; Reg="FA25-BSE-057";
}

//GETTER METHOD
public String getName(){
  return name;
}

public String getReg(){
  return Reg;
}

public int getAge(){
  return age;
}

//SETTER METHOD
public int setAge(int Age){
 if (Age>0){
  age=Age;
}
return age;
}
}