package com.acme.ledger

import org.slf4j.LoggerFactory

private val log = LoggerFactory.getLogger("MemberExport")

const val COL_EMAIL = "email_address"
const val CSS_EMAIL = "email_address"
const val METRIC_NAME = "phone_number"
const val DEFAULT_SENDER = "maria@example.com"
const val RETRY_LIMIT = 3

fun buildSelect(tableName: String, fieldList: List<String>): String =
    "SELECT ${fieldList.joinToString(",")} FROM $tableName"

fun export(row: Map<String, String>, el: Element, metrics: Metrics): String? {
    val sql = buildSelect("member_profile",
        listOf("email_address", "phone_number", "date_of_birth", "created_at"))
    val email = row[COL_EMAIL]
    val home = row["home_address"]
    val org = row["companyId"]
    el.addClass(CSS_EMAIL)
    metrics.increment(METRIC_NAME)
    log.info("Sending email to member")
    return email
}
