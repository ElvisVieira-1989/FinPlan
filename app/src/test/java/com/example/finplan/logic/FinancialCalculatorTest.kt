package com.example.finplan.logic

import org.junit.Test
import org.junit.Assert.*

class FinancialCalculatorTest {

    @Test
    fun `calculateExpenses should split salary correctly based on percentage`() {
        val salary = 5000.0
        val investmentPercentage = 20.0
        
        val expenses = FinancialCalculator.calculateExpenses(salary, investmentPercentage)
        
        // Investment should be 20% of 5000 = 1000
        val investment = expenses.find { it.name == "Investimentos" }
        assertNotNull(investment)
        assertEquals(1000.0, investment!!.amount, 0.01)
        assertEquals(20.0, investment.percentage, 0.01)
        
        // Sum of all parts should be equal to salary
        val totalAmount = expenses.sumOf { it.amount }
        assertEquals(salary, totalAmount, 0.01)
        
        // Sum of percentages should be 100%
        val totalPercentage = expenses.sumOf { it.percentage }
        assertEquals(100.0, totalPercentage, 0.01)
    }

    @Test
    fun `getInvestmentProfiles should generate three profiles with correct amounts`() {
        val investmentAmount = 1000.0
        val profiles = FinancialCalculator.getInvestmentProfiles(investmentAmount)
        
        assertEquals(3, profiles.size)
        
        profiles.forEach { profile ->
            // Each profile allocations should sum to the investment amount
            val totalAllocation = profile.allocations.sumOf { it.amount }
            assertEquals(investmentAmount, totalAllocation, 0.01)
            
            // Percentages should sum to 100%
            val totalPercentage = profile.allocations.sumOf { it.percentage }
            assertEquals(100.0, totalPercentage, 0.01)
        }
    }
}
