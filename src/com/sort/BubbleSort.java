package com.sort;

import java.util.Arrays;

/*
  冒泡排序特性
    1->时间复杂度
      最好情况: 数组已有序:O(n)
      最坏/平均情况: O(n^2)
    2->空间复杂度:O(1),原地排序,不需要额外空间
    3->稳定性:稳定,当两个元素相等时,不换位
 */
public class BubbleSort {
    public static void sort(int[] arr) {
        //如果数组为空,或者数组只有一个元素,不用排序
        if(arr == null || arr.length <=1){
            return;
        }

        int n = arr.length;
        //外层循环,最多排n-1次
        for(int i = 0; i < n-1; i++){
            //内层循环:每一轮把最大的排到最后,后面的元素之后不用再比
            for(int j = 0; j < n-i-1; j++){
                if(arr[j] > arr[j+1]){
                    //交换
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                 }

            }
        }

    }

    public static void main(String[] args) {
        int[] arr = {122,412412,412412,231,4,623,6232,43124,};
        System.out.println ("排序前"+ Arrays.toString(arr));
        sort(arr);
        System.out.println ("排序后"+ Arrays.toString(arr));
    }

}
