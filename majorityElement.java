class Solution {
    int majorityElement(int arr[]) {
        // code here
        int min=arr[0];
        int el=1;
        for(int i=0;i<arr.length;i++){
            if(min==arr[i]){
                el+=1;
            }
            else{
                el--;
            if(el==0){
                min=arr[i];
                el=1;
            }
        }
    }
    el=0;
    for(int num:arr){
        if(num==min){
            el++;
        }
        if(el>arr.length/2){
            return min;        }
    }
    return -1;
}
}
