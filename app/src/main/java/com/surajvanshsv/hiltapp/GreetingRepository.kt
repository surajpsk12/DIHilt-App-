package com.surajvanshsv.hiltapp

import javax.inject.Inject


// ye recipe hai agar resturant ka example le to , aur my application chef hai , aur my acitivity customer hai , ya koi bhi activity customer hai
class GreetingRepository @Inject constructor() {
    fun sayHello() : String {
        return "Hello From Hilt"
    }
}