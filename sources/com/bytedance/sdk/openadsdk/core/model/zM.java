package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.gA;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class zM extends cR {
    private cR icD;
    private final pvs pvs;
    private boolean vG;

    public zM(pvs r1) {
        this.pvs = r1;
        this.icD = r1.NB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int ABo() {
        return this.icD.ABo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int AEt() {
        return this.icD.AEt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public gA AMP() {
        return this.icD.AMP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<FilterWord> Ayu() {
        return this.icD.Ayu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String BHd() {
        return this.icD.BHd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int BHj() {
        return this.icD.BHj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<bNS> BSi() {
        return this.icD.BSi();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String BiC() {
        return this.icD.BiC();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int CL() {
        return this.icD.CL();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean CSZ() {
        return this.icD.CSZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public vG Ca() {
        return this.icD.Ca();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String CjQ() {
        return this.icD.CjQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String CvL() {
        return this.icD.CvL();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void CvL(int r2) {
        this.icD.CvL(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void CvL(String r2) {
        this.icD.CvL(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Cwg() {
        return this.icD.Cwg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean EAq() {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.qh() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int EFw() {
        return this.icD.EFw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Es() {
        this.icD.Es();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Eyq() {
        return this.icD.Eyq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean FFl() {
        return this.icD.FFl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean FJ() {
        return this.icD.FJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int FN() {
        return this.icD.FN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean GcG() {
        return this.icD.GcG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Gp() {
        return this.icD.Gp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Gp(int r2) {
        this.icD.Gp(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Gp(String r2) {
        this.icD.Gp(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String HWd() {
        return this.icD.HWd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean IL() {
        return this.icD.IL();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long IP() {
        return this.icD.IP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void IP(int r2) {
        this.icD.IP(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void IP(String r2) {
        this.icD.IP(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String[] Irm() {
        return this.icD.Irm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void JO() {
        this.icD.JO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Jd(int r2) {
        this.icD.Jd(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Jd(JSONObject r2) {
        this.icD.Jd(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Jd(boolean r2) {
        this.icD.Jd(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Jd() {
        return this.icD.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject Je() {
        return this.icD.Je();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Jpl() {
        return this.icD.Jpl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Ju() {
        return this.icD.Ju();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Ju(int r2) {
        this.icD.Ju(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Ju(String r2) {
        this.icD.Ju(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int LDD() {
        return this.icD.LDD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int LEC() {
        return this.icD.LEC();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String LGJ() {
        return this.icD.LGJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int LHy() {
        return this.icD.LHy();
    }

    public pvs.C0239pvs LmF() {
        return this.pvs.so();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Lxj() {
        return this.icD.Lxj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bykv.vk.openvk.component.video.api.vG.icD MA() {
        return this.icD.MA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject MY() {
        return this.icD.MY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Mnp() {
        return this.icD.Mnp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Mvw() {
        return this.icD.Mvw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public vA Mxy() {
        return this.icD.Mxy();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Mxy(int r2) {
        this.icD.Mxy(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Mxy(String r2) {
        this.icD.Mxy(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Mxy(boolean r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void NB(int r2) {
        this.icD.NB(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void NB(String r2) {
        this.icD.NB(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void NB(boolean r2) {
        this.icD.NB(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean NB() {
        return this.icD.NB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.openadsdk.core.ugen.NB.pvs NZI() {
        return this.icD.NZI();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean OBt() {
        return this.icD.OBt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int OT() {
        return this.icD.OT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void OT(int r2) {
        this.icD.OT(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void OT(String r2) {
        this.icD.OT(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean OUT() {
        return this.icD.OUT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Oa() {
        return this.icD.Oa();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String OhP() {
        return this.icD.OhP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void OhP(int r2) {
        this.icD.OhP(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<String> OyE() {
        return this.icD.OyE();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Pj() {
        return this.icD.Pj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Pj(int r2) {
        this.icD.Pj(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long QnQ() {
        return this.icD.QnQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void RGX() {
        this.icD.RGX();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject RKd() {
        return this.icD.RKd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean RgU() {
        return this.icD.RgU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void SE(int r2) {
        this.icD.SE(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean SE() {
        return this.icD.SE();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean SJ() {
        return this.icD.SJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean SLG() {
        return this.icD.SLG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    @Nullable
    public String Sn() {
        return this.icD.Sn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.openadsdk.core.ugen.NB.pvs TN() {
        return this.icD.TN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Tdd() {
        return this.icD.Tdd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public float UYh() {
        return this.icD.UYh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean Uv() {
        return this.icD.Uv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int VLm() {
        return this.icD.VLm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean VR() {
        return this.icD.VR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int VVr() {
        return this.icD.VVr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean VXe() {
        return this.icD.VXe();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Map<String, Object> Wby() {
        return this.icD.Wby();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public NB Wyp() {
        return this.icD.Wyp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Wyp(int r2) {
        this.icD.Wyp(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void Wyp(String r2) {
        this.icD.Wyp(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean XPz() {
        return this.icD.XPz();
    }

    @NonNull
    public List<cR> XY() {
        List<cR> r0 = this.pvs.vG();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new ArrayList();
    }

    public boolean YQ() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int Ye() {
        return this.icD.Ye();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String Yjw() {
        return this.icD.Yjw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int ZhG() {
        return this.icD.ZhG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ZhG(int r2) {
        this.icD.ZhG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ZhG(String r2) {
        this.icD.ZhG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public qh Zm() {
        return this.icD.Zm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public bNS ZsW() {
        return this.icD.ZsW();
    }

    public boolean aSt() {
        return this.pvs.sUS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int ae() {
        return this.icD.ae();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ae(int r2) {
        this.icD.ae(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean bGM() {
        return this.icD.bGM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public rCZ bNS() {
        return this.icD.bNS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void bNS(int r2) {
        this.icD.bNS(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void bNS(String r2) {
        this.icD.bNS(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String cGU() {
        return this.icD.cGU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String cQ() {
        return this.icD.cQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int cR() {
        return this.icD.cR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void cR(int r2) {
        this.icD.cR(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void cR(String r2) {
        this.icD.cR(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void cRf(int r2) {
        this.icD.cRf(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean cRf() {
        return this.icD.cRf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long cUm() {
        return this.icD.cUm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String cnN() {
        return this.icD.cnN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int dX() {
        return this.icD.dX();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dX(int r2) {
        this.icD.dX(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dX(String r2) {
        this.icD.dX(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int dx() {
        return this.icD.dx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dx(int r2) {
        this.icD.dx(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int dyT() {
        return this.icD.dyT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String dyT(String r2) {
        return this.icD.dyT(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void dyT(int r2) {
        this.icD.dyT(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int eOd() {
        return this.icD.eOd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public bNS ea() {
        return this.icD.ea();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String ekB() {
        return this.icD.ekB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public long elv() {
        return this.icD.elv();
    }

    public boolean equals(Object r2) {
        return this.icD.equals(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void fhd() {
        this.icD.fhd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean fl() {
        return this.icD.fl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Mxy gA() {
        return this.icD.gA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void gA(int r2) {
        this.icD.gA(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean gOj() {
        return this.icD.gOj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public cR.pvs gSd() {
        return this.icD.gSd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void gSd(int r2) {
        this.icD.gSd(r2);
    }

    public int hashCode() {
        return this.icD.hashCode();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(double r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(int r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(long r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(com.bykv.vk.openvk.component.video.api.vG.icD r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(bNS r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(JSONObject r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void icD(boolean r2) {
        this.icD.icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.openadsdk.core.yiw.pvs ig() {
        return this.icD.ig();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int jMV() {
        return this.icD.jMV();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int jhZ() {
        return this.icD.jhZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void jhZ(int r2) {
        this.icD.jhZ(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public AdSlot jlb() {
        return this.icD.jlb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void jlb(int r2) {
        this.icD.jlb(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<String> joF() {
        return this.icD.joF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int kj() {
        return this.icD.kj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void kj(int r2) {
        this.icD.kj(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void kj(String r2) {
        this.icD.kj(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean lHK() {
        return this.icD.lHK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int mRq() {
        return this.icD.mRq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int mnm() {
        return this.icD.mnm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void mnm(int r2) {
        this.icD.mnm(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void mnm(String r2) {
        this.icD.mnm(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bykv.vk.openvk.component.video.api.vG.icD mo() {
        return this.icD.mo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int nS() {
        return this.icD.nS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String neB() {
        return this.icD.neB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ny(int r2) {
        this.icD.ny(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void ny(String r2) {
        this.icD.ny(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean ny() {
        return this.icD.ny();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bykv.vk.openvk.component.video.api.vG.icD od() {
        return this.icD.od();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void od(int r2) {
        this.icD.od(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean pQ() {
        return this.icD.pQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject pR() {
        return this.icD.pR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean pY() {
        return this.icD.pY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(double r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(float r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(int r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(int r2, int r3) {
        this.icD.pvs(r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(com.bykv.vk.openvk.component.video.api.vG.icD r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(AdSlot r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(FilterWord r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Jd r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Ju r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Mxy r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(NB r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(bNS r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(cR.pvs r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(kj r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(qh r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(rCZ r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(vA r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(vG r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(com.bytedance.sdk.openadsdk.core.yiw.pvs r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(Map<String, Object> r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(boolean r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void pvs(String[] r2) {
        this.icD.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int qD() {
        return this.icD.qD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void qD(int r2) {
        this.icD.qD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Ju qVe() {
        return this.icD.qVe();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String qd() {
        return this.icD.qd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public Jd qh() {
        return this.icD.qh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void qh(int r2) {
        this.icD.qh(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void qh(String r2) {
        this.icD.qh(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int rCZ() {
        return this.icD.rCZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void rCZ(int r2) {
        this.icD.rCZ(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void rCZ(String r2) {
        this.icD.rCZ(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String rW() {
        return this.icD.rW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int rcB() {
        return this.icD.rcB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean reT() {
        return this.icD.reT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public double sDK() {
        return this.icD.sDK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int sP() {
        return this.icD.sP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sP(int r2) {
        this.icD.sP(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean sR() {
        return this.icD.sR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String sUS() {
        return this.icD.sUS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sUS(int r2) {
        this.icD.sUS(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sUS(String r2) {
        this.icD.sUS(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void sUS(boolean r2) {
        this.icD.sUS(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void so(int r2) {
        this.icD.so(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void so(String r2) {
        this.icD.so(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void so(boolean r2) {
        this.icD.so(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean so() {
        return this.icD.so();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int sq() {
        return this.icD.sq();
    }

    public void sq(int r3) {
        List<cR> r0 = this.pvs.vG();
        r0.size();
        if (r3 < r0.size()) goto L5;
        r3 = 0;
    L7:
        this.icD = r0.get(r3);
        this.vG = true;
        return;
    L5:
        if (r3 >= 0) goto L7;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean tCd() {
        return this.icD.tCd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String tQ() {
        return this.icD.tQ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public List<String> thO() {
        return this.icD.thO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String uc() {
        return this.icD.uc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void uc(int r2) {
        this.icD.uc(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void uc(String r2) {
        this.icD.uc(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void udE() {
        this.icD.udE();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int vA() {
        return this.icD.vA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vA(int r2) {
        this.icD.vA(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vA(String r2) {
        this.icD.vA(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(int r2) {
        this.icD.vG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(long r2) {
        this.icD.vG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(com.bykv.vk.openvk.component.video.api.vG.icD r2) {
        this.icD.vG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(bNS r2) {
        this.icD.vG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(JSONObject r2) {
        this.icD.vG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void vG(boolean r2) {
        this.icD.vG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean wS() {
        return this.icD.wS();
    }

    public pvs wgm() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public JSONObject wjr() {
        return this.icD.wjr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int wr() {
        return this.icD.wr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public com.bytedance.sdk.component.widget.icD.pvs xa() {
        return this.icD.xa();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int xyK() {
        return this.icD.xyK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int yTz() {
        return this.icD.yTz();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yWX(int r2) {
        this.icD.yWX(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean yWX() {
        return this.icD.yWX();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public boolean yhq() {
        return this.icD.yhq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String yiw() {
        return this.icD.yiw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yiw(int r2) {
        this.icD.yiw(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yiw(String r2) {
        this.icD.yiw(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void yiw(boolean r2) {
        this.icD.yiw(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public int zM() {
        return this.icD.zM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void zM(int r2) {
        this.icD.zM(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public void zM(String r2) {
        this.icD.zM(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.cR
    public String zn() {
        return this.icD.zn();
    }
}
