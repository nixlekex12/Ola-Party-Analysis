package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyLevelConfig extends AndroidMessage<FamilyLevelConfig, Builder> {
    public static final ProtoAdapter<FamilyLevelConfig> ADAPTER = null;
    public static final Parcelable.Creator<FamilyLevelConfig> CREATOR = null;
    public static final Long DEFAULT_LV = null;
    public static final String DEFAULT_LV_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String lv_name;

    @WireField(adapter = "net.ihago.money.api.family.FamilySubLevelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<FamilySubLevelConfig> sub_level_confs;

    public static final class Builder extends Message.Builder<FamilyLevelConfig, Builder> {
        public long lv;
        public String lv_name;
        public List<FamilySubLevelConfig> sub_level_confs;

        public Builder() {
            this.sub_level_confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyLevelConfig build() {
            return new FamilyLevelConfig(Long.valueOf(this.lv), this.lv_name, this.sub_level_confs, super.buildUnknownFields());
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder lv_name(String r1) {
            this.lv_name = r1;
            return this;
        }

        public Builder sub_level_confs(List<FamilySubLevelConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.sub_level_confs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyLevelConfig> r0 = ProtoAdapter.newMessageAdapter(FamilyLevelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0L;
    }

    public FamilyLevelConfig(Long r2, String r3, List<FamilySubLevelConfig> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FamilyLevelConfig(Long r2, String r3, List<FamilySubLevelConfig> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.lv = r2;
        this.lv_name = r3;
        this.sub_level_confs = Internal.immutableCopyOf("sub_level_confs", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyLevelConfig) == true) goto L8;
        return false;
    L8:
        FamilyLevelConfig r6 = (FamilyLevelConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L17;
        if (Internal.equals(this.lv_name, r6.lv_name) == false) goto L17;
        if (this.sub_level_confs.equals(r6.sub_level_confs) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.lv_name;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.sub_level_confs.hashCode();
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
        r0.lv = this.lv.longValue();
        r0.lv_name = this.lv_name;
        r0.sub_level_confs = Internal.copyOf(this.sub_level_confs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
