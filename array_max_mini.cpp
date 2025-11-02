#include<iostream>
using namespace std;
int main()
{
    int n, a[n];
    cin>>n;
    for(int i =0; i<n; i++)
    {
        cin>>a[i];
    }
  /*  int p=0, q=1;
    for(int i =0; i<n; i++)
    {
        if(p<a[i])
        {
            p=a[i];
            q=i+1;
        }

    }
    cout<<" max = "<<p<<endl;
    cout<<" max index = "<<q<<endl;
    int r=10000000,j=1;

    for(int i =0; i<n; i++)
    {
        if(r>a[i])
        {
            r=a[i];
            j=i+1;
        }

    }
    cout<<" mini = "<<r<<endl;
    cout<<" mini index = "<<j<<endl;*/
    int sum =0;
    for(int i =0; i<n; i++)
    {
        sum+=a[i];
    }

    cout << "sum = "<<sum;
}

