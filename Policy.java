public class Policy
{
    private int policyNumber;
    private String providerName;
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

    /**
     * No-arg constructor.
     */
    public Policy()
    {
        policyNumber = 0;
        providerName = "";
        firstName = "";
        lastName = "";
        age = 0;
        smokingStatus = "";
        height = 0.0;
        weight = 0.0;
    }

    /**
     * Constructor that initializes all fields.
     *
     * @param pNumber The policy number
     * @param pProvider The provider name
     * @param pFirst The policyholder's first name
     * @param pLast The policyholder's last name
     * @param pAge The policyholder's age
     * @param pSmoking The policyholder's smoking status
     * @param pHeight The policyholder's height in inches
     * @param pWeight The policyholder's weight in pounds
     */
    public Policy(int pNumber, String pProvider, String pFirst, String pLast,
                  int pAge, String pSmoking, double pHeight, double pWeight)
    {
        policyNumber = pNumber;
        providerName = pProvider;
        firstName = pFirst;
        lastName = pLast;
        age = pAge;
        smokingStatus = pSmoking;
        height = pHeight;
        weight = pWeight;
    }

    /**
     * Sets the policy number.
     *
     * @param pNumber The policy number
     */
    public void setPolicyNumber(int pNumber)
    {
        policyNumber = pNumber;
    }

    /**
     * Sets the provider name.
     *
     * @param pProvider The provider name
     */
    public void setProviderName(String pProvider)
    {
        providerName = pProvider;
    }

    /**
     * Sets the policyholder's first name.
     *
     * @param pFirst The first name
     */
    public void setFirstName(String pFirst)
    {
        firstName = pFirst;
    }

    /**
     * Sets the policyholder's last name.
     *
     * @param pLast The last name
     */
    public void setLastName(String pLast)
    {
        lastName = pLast;
    }

    /**
     * Sets the policyholder's age.
     *
     * @param pAge The age
     */
    public void setAge(int pAge)
    {
        age = pAge;
    }

    /**
     * Sets the smoking status.
     *
     * @param pSmoking The smoking status
     */
    public void setSmokingStatus(String pSmoking)
    {
        smokingStatus = pSmoking;
    }

    /**
     * Sets the height.
     *
     * @param pHeight The height in inches
     */
    public void setHeight(double pHeight)
    {
        height = pHeight;
    }

    /**
     * Sets the weight.
     *
     * @param pWeight The weight in pounds
     */
    public void setWeight(double pWeight)
    {
        weight = pWeight;
    }

    /**
     * Gets the policy number.
     *
     * @return The policy number
     */
    public int getPolicyNumber()
    {
        return policyNumber;
    }

    /**
     * Gets the provider name.
     *
     * @return The provider name
     */
    public String getProviderName()
    {
        return providerName;
    }

    /**
     * Gets the policyholder's first name.
     *
     * @return The first name
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Gets the policyholder's last name.
     *
     * @return The last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Gets the age.
     *
     * @return The age
     */
    public int getAge()
    {
        return age;
    }

    /**
     * Gets the smoking status.
     *
     * @return The smoking status
     */
    public String getSmokingStatus()
    {
        return smokingStatus;
    }

    /**
     * Gets the height.
     *
     * @return The height in inches
     */
    public double getHeight()
    {
        return height;
    }

    /**
     * Gets the weight.
     *
     * @return The weight in pounds
     */
    public double getWeight()
    {
        return weight;
    }

    /**
     * Calculates the policyholder's BMI.
     *
     * @return The BMI
     */
    public double calculateBMI()
    {
        return (weight * 703) / (height * height);
    }

    /**
     * Calculates the policy price.
     *
     * @return The policy price
     */
    public double calculatePolicyPrice()
    {
        double price = 600.0;

        if (age > 50)
        {
            price += 75.0;
        }

        if (smokingStatus.equalsIgnoreCase("smoker"))
        {
            price += 100.0;
        }

        if (calculateBMI() > 35)
        {
            price += (calculateBMI() - 35) * 20.0;
        }

        return price;
    }

    /**
     * Returns a formatted string containing policy information.
     *
     * @return A string representation of the policy
     */
    public String toString()
    {
        return "Policy Number: " + policyNumber +
               "\nProvider Name: " + providerName +
               "\nPolicyholder's First Name: " + firstName +
               "\nPolicyholder's Last Name: " + lastName +
               "\nPolicyholder's Age: " + age +
               "\nPolicyholder's Smoking Status (smoker/non-smoker): " + smokingStatus +
               "\nPolicyholder's Height: " + height + " inches" +
               "\nPolicyholder's Weight: " + weight + " pounds" +
               String.format("\nPolicyholder's BMI: %.2f", calculateBMI()) +
               String.format("\nPolicy Price: $%.2f", calculatePolicyPrice());
    }
}
