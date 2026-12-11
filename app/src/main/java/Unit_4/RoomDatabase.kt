package Unit_4

import android.app.Application
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cse226.ui.theme.CSE226Theme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.launch

class RoomDatabaseActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                StudentInfoScreen()
            }
        }
    }
}


@Entity
data class StudentInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val name: String,
    val phnum: Long
) {
    constructor(id: Int, name: String, phnum: String) : this(id, name, phnum.toLongOrNull() ?: 0L)
}

@Dao
interface StudentInfoOperations
{
    @Insert
    suspend fun addStudentDetail(s: StudentInfo)
    @Query( value= "SELECT * FROM StudentInfo")
    suspend fun fetchStudentInfo() : List<StudentInfo>
    @Update
    suspend fun updateStudentInfo(s: StudentInfo)
    @Delete
    suspend fun deleteStudentInfo(s: StudentInfo)
}

@Database(
    entities = [StudentInfo::class],
    version = 1
)

abstract class StudentInfoAbstraction: RoomDatabase()
{
    abstract fun studentInfo(): StudentInfoOperations
}

object StudentInfoDB
{
    fun getStudentInfoDB(c: Context): StudentInfoAbstraction
    {
        return Room.databaseBuilder(context = c, klass = StudentInfoAbstraction::class.java,
            name = "StudentInfoDB").build()
    }
}

class StudentInfoArchi(app: Application) :  AndroidViewModel(app) {
    val db= StudentInfoDB.getStudentInfoDB(app)
    var studentList by mutableStateOf<List<StudentInfo>>(emptyList())
        private set

    fun addStudentInfo(n:String,p: String)  {
        viewModelScope.launch {
            db.studentInfo().addStudentDetail(StudentInfo(id=0, name = n, phnum = p))
            getStudentInfo()
        }
    }
    fun getStudentInfo()  {
        viewModelScope.launch {
            studentList = db.studentInfo().fetchStudentInfo()
        }
    }
    fun updateStudentInfo(id:Int, name:String, phnum:String){
        viewModelScope.launch {
        db.studentInfo().updateStudentInfo(StudentInfo(id=id,name=name,phnum=phnum))
            getStudentInfo()
    }}
    fun deleteStudentInfo(s:StudentInfo){
        viewModelScope.launch{
        db.studentInfo().deleteStudentInfo(s)
            getStudentInfo()
    }}
}





@Composable
fun StudentInfoScreen(viewModel: StudentInfoArchi = viewModel()){
    var name by remember { mutableStateOf("") }
    var phnum by remember { mutableStateOf("") }

    LaunchedEffect(Unit){
        viewModel.getStudentInfo()
    }

    Column(modifier = Modifier.fillMaxSize().padding(30.dp)){
        OutlinedTextField(value = name, onValueChange = {name = it}, label = { Text("Enter Student Name") })
        OutlinedTextField(value=phnum, onValueChange = {phnum = it}, label = { Text("Enter Student Phnum") })
        Button(onClick={
            if(name.isNotBlank() && phnum.isNotBlank()){
                viewModel.addStudentInfo(name,phnum)
                name = ""
                phnum = ""
            }
        }){
            Text("Add Student")
        }


        Spacer(modifier = Modifier.padding(10.dp))
        LazyColumn(modifier = Modifier.weight(1f)){
            items(viewModel.studentList){ student ->

                Text(
                    text="${student.name}-${student.phnum}"
                )
                Row(modifier = Modifier.fillMaxWidth()) {
                    Button(onClick = {
                        viewModel.updateStudentInfo(student.id, name, phnum)
                    }) {
                        Text("Update Student")
                    }
                    Spacer(modifier = Modifier.padding(5.dp))

                    Button(onClick = {
                        viewModel.deleteStudentInfo(student)
                    }) {
                        Text("Delete Student")
                    }
                }
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CSE226Theme {
        StudentInfoScreen()
    }
}