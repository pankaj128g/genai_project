package com.GENAI_PROJECT.genai_project.ai_tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTool {

    @Tool(description = """
            Perform Arithmetic calculations.
            Supported operatioons : add, subtract, multiply, divide, mod, power.    
            """)
    public double calculate(
            @ToolParam(description = "operation : add, subtract, multiply,divide, mod, power")
            String operation,

            @ToolParam(description = "First number")
            double a,

            @ToolParam(description = "Second Number")
            double b)
    {
        System.out.println("Calculator called");

        if (operation.equals("add"))
        {
            return a + b;
        }

        else if (operation.equals("subtract"))
        {
            return a - b;
        }

        else if (operation.equals("multiply"))
        {
            return a * b;
        }

        else if (operation.equals("divide"))
        {
            if (b == 0)
            {
                throw new IllegalArgumentException("Cannot divide By Zero");
            }
            return a / b;
        }

        else if (operation.equals("mod"))
        {
            if (b == 0)
            {
                throw new IllegalArgumentException("Cannot calculate mod");
            }
        }
        else if (operation.equals("power")) {
            {
                return Math.pow(a,b);
            }
        }

        else {
            throw new IllegalArgumentException("Unsupported Operations :" +operation);
        }

        return 0;
    }
}
