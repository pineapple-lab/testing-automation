package com.papa.SPACELOGIK.guru.task;

import com.papa.SPACELOGIK.guru.pom.AssignGuruPO;

public class AssignGuruTask {
    AssignGuruPO po = new AssignGuruPO();
    public void assignConstructionGuru(){
        po.clickAssignConstructionGuru();
        po.clickConfirmAssignGuru();
    }
    public void assignWorkplaceGuru(){
        po.clickAssignWorkplaceGuru();
        po.clickConfirmAssignGuru();
    }
    public void assignTransactionAssistant(){
        po.clickAssignTransactionAssistant();
        po.clickConfirmAssignGuru();
    }
    public void assignAssistant(){
        po.clickAssignAssistant();
        po.clickConfirmAssignGuru();
    }
    public void assignAllGuruRol(){
        assignConstructionGuru();
        assignWorkplaceGuru();
        assignTransactionAssistant();
        assignAssistant();
    }
}
