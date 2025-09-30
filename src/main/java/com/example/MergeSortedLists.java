package com.example;

import java.util.ArrayList;
import java.util.List;

public class MergeSortedLists {

    public static List<Integer> mergeSortedLists(List<Integer> list1, List<Integer>list2){

        List<Integer> result = new ArrayList<>();

        int indexForList1 =0;
        int indexForList2 = 0;

        while (indexForList1< list1.size() && indexForList2<list2.size()){

            if (list1.get(indexForList1) >= list2.get(indexForList2)){

                var element = list2.get(indexForList2);
                result.add(element);
                indexForList2++;
            }
            else {
                var element = list1.get(indexForList1);
                result.add(element);
                indexForList1++;

            }

        }

        while (indexForList1<list1.size()){
            result.add(list1.get(indexForList1));
            indexForList1++;
        }

        while (indexForList2<list2.size()){
            result.add(list2.get(indexForList2));
            indexForList2++;
        }

        return result;
    }
}
