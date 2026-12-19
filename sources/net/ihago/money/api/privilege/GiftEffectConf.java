package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftEffectConf extends AndroidMessage<GiftEffectConf, Builder> {
    public static final ProtoAdapter<GiftEffectConf> ADAPTER = null;
    public static final Parcelable.Creator<GiftEffectConf> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "net.ihago.money.api.privilege.GELevelConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GELevelConf> lv_confs;

    public static final class Builder extends Message.Builder<GiftEffectConf, Builder> {
        public long id;
        public List<GELevelConf> lv_confs;

        public Builder() {
            this.lv_confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftEffectConf build() {
            return new GiftEffectConf(Long.valueOf(this.id), this.lv_confs, super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder lv_confs(List<GELevelConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.lv_confs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftEffectConf> r0 = ProtoAdapter.newMessageAdapter(GiftEffectConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
    }

    public GiftEffectConf(Long r2, List<GELevelConf> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GiftEffectConf(Long r2, List<GELevelConf> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.lv_confs = Internal.immutableCopyOf("lv_confs", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftEffectConf) == true) goto L8;
        return false;
    L8:
        GiftEffectConf r6 = (GiftEffectConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (this.lv_confs.equals(r6.lv_confs) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.lv_confs.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.lv_confs = Internal.copyOf(this.lv_confs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
