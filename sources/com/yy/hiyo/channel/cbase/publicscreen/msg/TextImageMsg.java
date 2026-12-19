package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes6.dex */
public class TextImageMsg extends BaseImMsg {

    @KvoFieldAnnotation(name = "dataChange")
    private Object dataChange;
    private ImageMsg imageMsg;
    private PureTextMsg textMsg;

    public TextImageMsg(BaseImMsg r1) {
        super(r1);
    }

    public Object getDataChange() {
        return this.dataChange;
    }

    public ImageMsg getImageMsg() {
        return this.imageMsg;
    }

    public PureTextMsg getTextMsg() {
        return this.textMsg;
    }

    public void setDataChange(Object r2) {
        setValue("dataChange", r2);
    }

    public void setImageMsg(ImageMsg r1) {
        this.imageMsg = r1;
    }

    public void setTextMsg(PureTextMsg r1) {
        this.textMsg = r1;
    }
}
