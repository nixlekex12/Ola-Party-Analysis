package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdSceneInfo extends AndroidMessage<AdSceneInfo, Builder> {
    public static final ProtoAdapter<AdSceneInfo> ADAPTER = null;
    public static final Parcelable.Creator<AdSceneInfo> CREATOR = null;
    public static final Integer DEFAULT_SCENE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.matrix.advert.api.mgr.AdLimitation#ADAPTER", tag = 2)
    public final AdLimitation limitation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer scene_type;

    public static final class Builder extends Message.Builder<AdSceneInfo, Builder> {
        public AdLimitation limitation;
        public int scene_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdSceneInfo build() {
            return new AdSceneInfo(Integer.valueOf(this.scene_type), this.limitation, super.buildUnknownFields());
        }

        public Builder limitation(AdLimitation r1) {
            this.limitation = r1;
            return this;
        }

        public Builder scene_type(Integer r1) {
            this.scene_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AdSceneInfo> r0 = ProtoAdapter.newMessageAdapter(AdSceneInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCENE_TYPE = 0;
    }

    public AdSceneInfo(Integer r2, AdLimitation r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AdSceneInfo(Integer r2, AdLimitation r3, ByteString r4) {
        super(ADAPTER, r4);
        this.scene_type = r2;
        this.limitation = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdSceneInfo) == true) goto L8;
        return false;
    L8:
        AdSceneInfo r6 = (AdSceneInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.scene_type, r6.scene_type) == false) goto L15;
        if (Internal.equals(this.limitation, r6.limitation) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.scene_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AdLimitation r6 = this.limitation;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.scene_type = this.scene_type.intValue();
        r0.limitation = this.limitation;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
