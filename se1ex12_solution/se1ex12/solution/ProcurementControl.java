package se1ex12.solution;

/*
 * University of Aizu [Introduction to Software Engineering] Exercise material
 *
 * Class: ProcurementControl
 *
 * Date: 2017/07/01
 *
 * author: University of Aizu & Nihon Unisys, Ltd. Technical Research Institute
 *
 */
/*
 *
 * Complete the implementation of this class "ProcurementControl"
 *
 */
import java.sql.SQLException;
import java.util.Date;

public class ProcurementControl {
  // Declare necessary variables
  private Procurement procurement;
  private DBAccess dbAccess;

  // For this exercise, keep the constructor as it is
  public ProcurementControl() throws ClassNotFoundException, SQLException {
    // Initialization of DBAccess is simplified for this exercise since database access is replaced
    // by stub operations
    dbAccess = new DBAccess();
  }

  // Declare and implement necessary methods
  public ProcurementStaff getStaff(String staffCode) {
    ProcurementStaff procurementStaff = new ProcurementStaff(staffCode, dbAccess);
    if (!procurementStaff.checkStaff()) {
      procurementStaff = null;
    }
    // If staffCode is incorrect, return null
    return procurementStaff;
  }

  public Material getMaterial(String materialCode) {
    Material material = new Material(materialCode, dbAccess);
    if (!material.checkMaterial()) {
      material = null;
    }
    // If materialCode is incorrect, return null
    return material;
  }

  public Procurement getProcurement(String procurementId) {
    Procurement procurement = new Procurement(procurementId, dbAccess);
    if (!procurement.checkProcurement()) {
      procurement = null;
    }
    // If procurementId is incorrect, return null
    return procurement;
  }

  public boolean recordProcurement(String procurementId, String staffCode, String materialCode,
      Integer amount, Date requestedDate) {
    procurement =
        new Procurement(procurementId, staffCode, materialCode, amount, requestedDate, dbAccess);
    return procurement.addProcurement();
  }

  public boolean recordDelivery(String procurementId, Date deliveryDate) {
    procurement = getProcurement(procurementId);
    if (procurement == null) {
      return false;
    }
    procurement.setDeliveryDate(deliveryDate);
    procurement.setProcurementStatus(procurement.STATUS_DELIVERED);
    return procurement.setDeliveryCompleted();
  }
}
