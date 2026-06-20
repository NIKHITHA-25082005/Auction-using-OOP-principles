package Model;

abstract public class User {
int id;
String name;
Item c;
User(int id,String name2,Item c)
{
	this.id=id;
	this.name=name2;
	this.c=c;
}
abstract public String details();
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Item getC() {
	return c;
}
public void setC(Item c) {
	this.c = c;
}
}
