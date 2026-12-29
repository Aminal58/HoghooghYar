package ir.hoghooghyar.app
data class YearRates(val year:Int, val dailyMinimumWage:Long?=null, val dailySeniority:Long?=null, val housing:Long?=null, val food:Long?=null, val marital:Long?=null, val childDaily:Long?=null, val employeeInsurance:Double?=null, val employerInsurance:Double?=null, val officialSource:String?=null, val verified:Boolean=false)
object HistoricalYearCatalog { val years=(1370..1405).map { YearRates(it) }; fun get(year:Int)=years.firstOrNull { it.year==year } }
