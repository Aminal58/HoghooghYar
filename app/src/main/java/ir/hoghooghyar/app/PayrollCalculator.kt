package ir.hoghooghyar.app
data class PayrollInput(val year:Int,val workedDays:Int,val overtimeHours:Double=0.0,val nightHours:Double=0.0,val fridayHours:Double=0.0)
data class PayrollResult(val gross:Long?,val net:Long?,val message:String)
object PayrollCalculator {
 fun calculate(input:PayrollInput,rates:YearRates?):PayrollResult {
  if(input.workedDays !in 0..31) return PayrollResult(null,null,"روزهای کارکرد باید بین صفر تا ۳۱ باشد.")
  if(rates==null || !rates.verified || rates.dailyMinimumWage==null) return PayrollResult(null,null,"اطلاعات قانونی سال ${input.year} هنوز تکمیل و تأیید نشده است.")
  return PayrollResult(null,null,"قواعد کامل بیمه، مالیات، مزایا و ضرایب این سال هنوز وارد نشده است.")
 }
}
