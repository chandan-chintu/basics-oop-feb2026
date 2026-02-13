package interfaceexample;

public class SampleChild implements SampleInterface, SampleInterface2{

    @Override
    public void sample1() {
        System.out.println("sample1 implementation in SampleChild");
        System.out.println("xyz is : "+SampleInterface.xyz);
        System.out.println("pqr is : "+SampleInterface.pqr);
    }

    @Override
    public void sample2() {
        System.out.println("sample2 implementation in SampleChild");
        System.out.println("abc is : "+SampleInterface.abc);
        System.out.println("mno is : "+SampleInterface.mno);
    }

    @Override
    public void sample3() {
        System.out.println("sample3 implementation in SampleChild");
    }

    @Override
    public void sample5() {

    }

    @Override
    public void sample4() {
        System.out.println("sample4 implementation in SampleChild");
    }
}
