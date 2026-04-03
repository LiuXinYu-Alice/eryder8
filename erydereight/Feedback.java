package erydereight;

public class Feedback {
    private String firstName;
    private String lastName;
    private String email;
    private String completeFeedback;
    private String reviewID;
    private boolean longFeedback;

    public Feedback(String firstName,String lastName,String email){
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    public String getFirstName(){
        return firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public String getLastName(){
        return lastName;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return email;
    }
    public void setCompleteFeedback(String completeFeedback){
        this.completeFeedback=completeFeedback;
    }
    public String getCompleteFeedback(){
        return completeFeedback;
    }
    public void setReviewID(String reviewID){
        this.reviewID=reviewID;
    }
    public String getReviewID(){
        return reviewID;
    }
    public void setLongFeedback(boolean longFeedback){
        this.longFeedback=longFeedback;
        if(longFeedback){
            System.out.println("The sentence is more than 500 characters now!");
        }
    }
    public boolean getLongFeedback(){
        return longFeedback;
    }

    public void analyseFeedback(boolean isConcatenation,String sent1,String sent2,String sent3,String sent4,String sent5){
        if (isConcatenation) {
            completeFeedback=feedbackUsingConcatenation(sent1,sent2,sent3,sent4,sent5);
            checkFeedbackLength(completeFeedback);
            createReviewID(firstName,lastName,completeFeedback);
        }
        else{
            completeFeedback=feedbackUsingStringBuilder(sent1,sent2,sent3,sent4,sent5).toString();
            checkFeedbackLength(completeFeedback);
            createReviewID(firstName,lastName,completeFeedback);
        }
    }
    private String feedbackUsingConcatenation(String sent1,String sent2,String sent3,String sent4,String sent5){
        String concatenatedFeedback=" ";
        concatenatedFeedback=sent1+" "+sent2+" "+sent3+" "+sent4+" "+sent5;
        return concatenatedFeedback;
    }
    private StringBuilder feedbackUsingStringBuilder(String sent1,String sent2,String sent3,String sent4,String sent5){
        StringBuilder sb=new StringBuilder();
        sb.append(sent1);
        sb.append(" ");
        sb.append(sent2);
        sb.append(" ");
        sb.append(sent3);
        sb.append(" ");
        sb.append(sent4);
        sb.append(" ");
        sb.append(sent5);
        return sb;
    }
    private boolean checkFeedbackLength(String completeFeedback){
        if (completeFeedback.length()>500){
            longFeedback=true;
        }
        else{
            longFeedback=false;
        }
        return longFeedback;
    }
    private void createReviewID(String firstName,String lastName,String completeFeedback){
        /*String name=firstName+lastName;
        String name1=name.substring(2,6);
        String name2=name1.toUpperCase();
        String completeFeedback1=completeFeedback.substring(10,15);
        String completeFeedback2=name2+completeFeedback1;
        String completeFeedback3=completeFeedback2.toLowerCase();
        String finalString=completeFeedback3+completeFeedback.length()+"_";
        System.currentTimeMillis();*/
        reviewID=((firstName+lastName).substring(2,6).toUpperCase()+completeFeedback.substring(10,15).toLowerCase()+completeFeedback.length()+"_"+System.currentTimeMillis()).replace(" ","");
    }
    @Override
    public String toString(){
        return "first name:"+firstName+"\n"+"last name:"+lastName+"\n"+"email:"+email+"\n"+"complete feedback string:"+completeFeedback+"\n"+"feedback long:"+longFeedback+"\n"+"reviewID:"+reviewID;
    }

}


