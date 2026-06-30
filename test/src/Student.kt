class Student (
    val name:String,
    val age:Int,
    val major:String
)

fun main() {
    val list = mutableListOf<Student>()
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    list.add(Student("sy",21,"CNTT"))
    for(i in list){
        println(i)
    }

    val result = list.filter { it.age > 20 }
    println(result)
}