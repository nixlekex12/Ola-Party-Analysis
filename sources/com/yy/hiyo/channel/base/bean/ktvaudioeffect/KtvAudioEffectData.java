package com.yy.hiyo.channel.base.bean.ktvaudioeffect;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.list.a;

/* JADX INFO: loaded from: classes6.dex */
public class KtvAudioEffectData extends e {

    @KvoFieldAnnotation(name = "curaudioeffectselect")
    public int curKtvAudioEffectSelect;

    @KvoFieldAnnotation(name = "curaudioeffectenable")
    public boolean ktvAudioEffectEnable;

    @KvoFieldAnnotation(name = "ktvaudioeffect")
    public a<Object> ktvAudioEffectList;

    public KtvAudioEffectData() {
        this.ktvAudioEffectList = new a(this, "ktvaudioeffect");
        this.curKtvAudioEffectSelect = 0;
        this.ktvAudioEffectEnable = true;
    }
}
