public int consolidate()
{
    int removed = 0;

    for (int i = 0; i < items.size(); i++)
    {
        item first = items.get(i);
        int j = i + 1;

    while (j < items.size())
    {
        item other = items.get(j);
        if (other.getName().equals(first.getName()))
        {
              first.setQuantity(first.getQuantity() + other.getQuantity());
              items.remove(j);  
              removed++;
        }
         else
        {
            j++;
        }
        
    }  
}
    return removed;
}
