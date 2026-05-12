package ru.ustate.ustateapi.database


import org.ktorm.database.Database
import org.ktorm.entity.sequenceOf
import org.ktorm.schema.Table
import org.ktorm.schema.int
import org.ktorm.schema.varchar
import ru.ustate.ustateapi.utils.dotenv

object DB {
    val instance = Database.connect(dotenv["DATABASE_URL"])


}

object User : Table<Nothing>("t_users") {
    val id = int("id").primaryKey()
    val discordId = varchar("discordId")
    val discordName = varchar("discordName")
    val discordAvatar = varchar("discordAvatar")
}
