/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package status;

/**
 * MidTerm-Exam
 *
 * @author srinivsi
 */
public class StausUser {

    public void statusDetail(StatusCode code) {
        StatusMessage message;

        switch (code) {
            case ZERO:
                message = StatusMessage.REJECTED;
                break;
            case ONE:
                message = StatusMessage.PENDING;
                break;
            case TWO:
                message = StatusMessage.PROCESSING;
                break;
            case THREE:
                message = StatusMessage.APPROVED;
                break;
            case FOUR:
                message = StatusMessage.COMPLETED;
                break;
            default:
                System.out.println("NOT VALID CODE");
                return;
        }

        System.out.println(message);
    }
}
