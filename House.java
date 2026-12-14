public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int bedrooms;
    private int sqFt;

    //create a default constructor
    public House()
    {
        address = "";
        forSale = false;
        bedrooms = 0;
        sqFt = 0;
    }

    //create a constructor
    public House(String newAddress, boolean isForSale, int numBedrooms, int numSqFt)
    {
        address = newAddress;
        forSale = isForSale;
        bedrooms = numBedrooms;
        sqFt = numSqFt;
    }
    
    //create 4 accessors/"Getters"
    public String getAddress()
    {
        return address;
    }
    
    public boolean getSaleStatus()
    {
        return forSale;
    }
    
    public int getBedrooms()
    {
        return bedrooms;
    }
    
    public int getSqFt()
    {
        return sqFt;
    }
    
    //create 4 mutators/"Setters"
    
    public void setAddress(String newAddress)
    {
        address = newAddress;
    }

    public void setSaleStatus(boolean isForSale)
    {
        forSale = isForSale;
    }

    public void setBedrooms(int numBedrooms)
    {
        bedrooms = numBedrooms;
    }

    public void setSqFt(int numSqFt)
    {
        sqFt = numSqFt;
    }

    //create a toString method
    
    public String toString()
    {
        return "Address: " + address + "\nFor Sale: " + forSale + "\nBedrooms: " + bedrooms + "\nSquare Feet: " + sqFt;
    }

    //create a .equals method
    public boolean equals(House otherHouse)
    {
        if (this.address.equals(otherHouse.address) && this.forSale == otherHouse.forSale && this.bedrooms == otherHouse.bedrooms && this.sqFt == otherHouse.sqFt)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    //public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
    public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    {
        int count = 0;
        if (!forSale)
        {
            System.out.println("This house is not for sale.");
            return 0;
        }
        
        if (startHour > endHour)
        {
            endHour += 12;
        }
        
        int startMin = startHour * 60;
        int endMin = endHour * 60;
        
        for (int i = startMin; i <= (endMin - showingMinutes); i += showingMinutes)
        {
            
            count++;
            String schedule = "";
            if ((i % 60) < 10)
            {
                schedule += "Start Time: " + (i / 60) + ":0" + (i % 60);
            }
            else
            {
                schedule += "Start Time: " + (i / 60) + ":" + (i % 60);
            }
            if ((((i + showingMinutes) % 60)) < 10)
            {
                schedule += "\nEnd Time: " + ((i + showingMinutes) / 60) + ":0" + ((i + showingMinutes) % 60);
            }
            else
            {
                schedule += "\nEnd Time: " + ((i + showingMinutes) / 60) + ":" + ((i + showingMinutes) % 60);
            }
            System.out.println(schedule);
        }
        return count;
    }
    
}
