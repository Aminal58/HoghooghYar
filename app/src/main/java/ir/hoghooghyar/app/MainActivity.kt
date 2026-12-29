package ir.hoghooghyar.app
import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.*
class MainActivity:Activity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
  val box=LinearLayout(this).apply{orientation=1;gravity=Gravity.CENTER_HORIZONTAL;setPadding(32,40,32,32);layoutDirection=LinearLayout.LAYOUT_DIRECTION_RTL}
  fun field(hintText:String,initial:String=""):EditText=EditText(this).apply{hint=hintText;setText(initial);textSize=16f}
  box.addView(TextView(this).apply{text="حقوق‌یار";textSize=30f;gravity=Gravity.CENTER})
  box.addView(TextView(this).apply{text="سامانه محاسبه حقوق و دستمزد قانون کار";textSize=16f;gravity=Gravity.CENTER})
  val year=field("سال شمسی","1405");val days=field("روزهای کارکرد");val extra=field("ساعات اضافه‌کاری","0")
  box.addView(year);box.addView(days);box.addView(extra)
  val out=TextView(this).apply{textSize=16f}
  box.addView(Button(this).apply{text="بررسی و محاسبه";setOnClickListener{
   val y=year.text.toString().toIntOrNull();val d=days.text.toString().toIntOrNull()
   out.text=if(y==null||d==null||y !in 1370..1405||d !in 0..31)"سال یا روز کارکرد معتبر نیست." else PayrollCalculator.calculate(PayrollInput(y,d,extra.text.toString().toDoubleOrNull()?:0.0),HistoricalYearCatalog.get(y)).message
  }})
  box.addView(out);box.addView(TextView(this).apply{text="نسخه پایه: بانک تاریخی هنوز باید با اسناد رسمی تکمیل شود؛ محاسبه قطعی تا آن زمان غیرفعال است."})
  setContentView(ScrollView(this).apply{addView(box)})
 }
}
