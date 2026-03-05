package com.example.cgpaapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Medium
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cgpaapp1.ui.theme.CgpaApp1Theme
data class Semester(val grade: String, val credit: Int)

class MainActivity : ComponentActivity() {
    private var semesters: MutableList<Semester> = mutableListOf()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CgpaApp1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background

                ){
                    CGPA(semesters)
                }
            }
        }
    }
}




@Composable
fun CGPA(semesters : MutableList<Semester>) {
    var grade1 by remember { mutableStateOf( "")}
    var credit1 by remember { mutableStateOf<Int?>( null)}
    var grade2 by remember { mutableStateOf( "")}
    var credit2 by remember { mutableStateOf<Int?>( null)}
    var grade3 by remember { mutableStateOf( "")}
    var credit3 by remember { mutableStateOf<Int?>( null)}
    var grade4 by remember { mutableStateOf( "")}
    var credit4 by remember { mutableStateOf<Int?>( null)}
    var grade5 by remember { mutableStateOf( "")}
    var credit5 by remember { mutableStateOf<Int?>( null)}
    var cgpa by remember { mutableStateOf( 0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Text(
            text = "CGPA CALCULATOR \n For College Students", modifier = Modifier.fillMaxWidth(),
            style = TextStyle(
                fontSize = 20.sp, textAlign = TextAlign.Center,
                color = Color(0XFF000000),
                fontWeight = FontWeight.Bold
            )
        )
        Spacer(modifier = Modifier.padding(top = 10.dp))
        SubjectText(subject = "Subject 1")
        GradeTextField(grade1){grade1 = it}
        Spacer8dp()
        CreditTextField(credit1 ){credit1 = it}
        Spacer8dp()
        SubjectText(subject = "Subject 2")
        GradeTextField(grade2){grade2 = it}
        Spacer8dp()
        CreditTextField(credit2){credit2 = it}
        Spacer8dp()
        SubjectText(subject = "Subject 3")
        GradeTextField(grade3){grade3 = it}
        Spacer8dp()
        CreditTextField(credit3){credit3 = it}
        Spacer8dp()
        SubjectText(subject = "Subject 4")
        GradeTextField(grade4){grade4 = it}
        Spacer8dp()
        CreditTextField(credit4){credit4 = it}
        Spacer8dp()
        SubjectText(subject = "Subject 5")
        GradeTextField(grade5){grade5 = it}
        Spacer8dp()
        CreditTextField(credit5){credit5 = it}
        Spacer8dp()
        Row() {
            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {/*TODO*/
                        val semester = Semester (grade1, credit1 ?:0)
                        semesters.add(semester)
                        val totalCredit = semesters.sumOf {it.credit}
                        val totalGradePoints = semesters.sumOf {calculateGradePoints(it.grade,it.credit)}
                        if(totalCredit>0){
                            cgpa = totalGradePoints / totalCredit.toDouble()
                        } else {
                            cgpa = 0.0
                        }
                        grade1 = ""
                        credit1 = null
                        grade2 = ""
                        credit2 = null
                        grade3 = ""
                        credit3 = null
                        grade4 = ""
                        credit4 = null
                        grade5 = ""
                        credit5 = null
                    }, colors = ButtonDefaults.buttonColors(
                        Color(0XFFBEABE0),
                    ), shape = RoundedCornerShape(15.dp)
                ) {
                    Text(
                        text = "Calculate CGPA",
                        fontSize = 16.sp,
                        color = Color.Black,
                        fontWeight = Medium
                    )
                }
                Surface(
                    modifier = Modifier
                        .width(170.dp)
                        .wrapContentHeight(),
                    color = Color(0XFF263238),
                    shape = RoundedCornerShape(15.dp)
                ) {
                    Text(
                        modifier = Modifier.padding(start = 10.dp),
                        text = "Your All Time\nCGPA : $cgpa",
                        style = TextStyle(
                            fontWeight = Medium
                        ),
                        fontSize = 16.sp,
                        color = Color(0XFFFFFFFF)
                    )
                }

            }
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 10.dp),
                color = Color(0XFF263238),
                shape = RoundedCornerShape(15.dp)
            ) {
                Column() {
                    Text(
                        modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center,
                        text = ("Previous Semester"),
                        style = TextStyle(
                            fontWeight = FontWeight.Medium
                        ),
                        fontSize = 16.sp,
                        color = Color(0XFFFFFFFF)
                    )
                    Spacer(modifier = Modifier.padding(top = 10.dp))
                    Spacer8dp()
                    if(semesters.isNotEmpty()){
                        for (semester in semesters){
                            Text(
                                text = "Grade: ${semester.grade} ",
                                color = Color(0XFFFFFFFF),
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start,
                            )}}
                    Spacer(modifier = Modifier.padding(top = 5.dp))
                    Spacer8dp()
                    if(semesters.isNotEmpty()){
                        for (semester in semesters){
                            Text(
                                text = "Credit: ${semester.credit}",
                                color = Color(0XFFFFFFFF),
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start,
                            )}}
                }


            }


        }

    }

}

fun calculateGradePoints(grade: String, credit: Int): Double {
    return   when (grade.uppercase()){
        "O" -> 10.0
        "A" -> 9.0
        "B" -> 8.0
        "C" -> 7.0
        "D" -> 6.0
        else -> 0.0
    } * credit
}


@Composable
fun Spacer8dp(){
    Spacer(modifier = Modifier.padding(top = 8.dp))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectText(subject : String){
    Text(
        text = subject ,modifier = Modifier.fillMaxWidth(),
        style = TextStyle(
            fontSize = 18.sp,
            color = Color(0XFF000000),
            fontWeight = FontWeight.Bold
        )
    )
    Spacer(modifier = Modifier.padding(top = 3.dp))

}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradeTextField(grade: String, onValueChange: (String) -> Unit) {
    TextField(
        value = grade,
        onValueChange = { text ->
            onValueChange(text)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(47.dp),
        label = {
            Text(
                text = "Enter Grade",
                color = Color.White,
                fontSize = 12.sp
            )
        },
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedContainerColor = Color(0xFF1E88E5),
            unfocusedContainerColor = Color(0xFF1E88E5),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        shape = RoundedCornerShape(10.dp),
        textStyle = TextStyle(
            fontSize = 12.sp,
            color = Color.White

        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreditTextField(credit: Int?, onValueChange: (Int?) -> Unit) {
    TextField(
        value = credit?.toString() ?: "",
        onValueChange = { text ->
            onValueChange(text.toIntOrNull())
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(47.dp),
        label = {
            Text(
                text = "Enter Credit",
                color = Color.Black,
                fontWeight = Medium,
                fontSize = 13.sp
            )
        },
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedContainerColor = Color(0xFF7E57C2),
            unfocusedContainerColor = Color(0xFF7E57C2),
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black
        ),
        shape = RoundedCornerShape(10.dp),
        textStyle = TextStyle(
            fontSize = 10.sp,
            color = Color.Black, fontWeight = Medium
        )
    )
}

//@Preview(showBackground = true)
//@Composable
//fun CGPAPreview() {
//    CgpaApp1Theme {
//        CGPAPreview()
//    }
//}
@Preview(showBackground = true)
@Composable
fun CGPAPreview() {
    val semesters = mutableListOf<Semester>()
    CgpaApp1Theme {
        CGPA(semesters)
    }
}









