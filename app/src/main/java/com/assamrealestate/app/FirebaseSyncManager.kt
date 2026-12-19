package com.assamrealestate.app

import com.google.firebase.database.FirebaseDatabase

object FirebaseSyncManager {
    fun database() = FirebaseDatabase.getInstance()
}
