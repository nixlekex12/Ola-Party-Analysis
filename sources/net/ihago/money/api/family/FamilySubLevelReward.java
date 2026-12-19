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
public final class FamilySubLevelReward extends AndroidMessage<FamilySubLevelReward, Builder> {
    public static final ProtoAdapter<FamilySubLevelReward> ADAPTER = null;
    public static final Parcelable.Creator<FamilySubLevelReward> CREATOR = null;
    public static final String DEFAULT_FAMILY_BIG_MEDAL = "";
    public static final Long DEFAULT_SUB_LV = null;
    public static final Long DEFAULT_SUB_LV_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String family_big_medal;

    @WireField(adapter = "net.ihago.money.api.family.FamilyPrivilege#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<FamilyPrivilege> family_privileges;

    @WireField(adapter = "net.ihago.money.api.family.GoodsSummary#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<GoodsSummary> member_privileges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sub_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sub_lv_score;

    public static final class Builder extends Message.Builder<FamilySubLevelReward, Builder> {
        public String family_big_medal;
        public List<FamilyPrivilege> family_privileges;
        public List<GoodsSummary> member_privileges;
        public long sub_lv;
        public long sub_lv_score;

        public Builder() {
            this.family_privileges = Internal.newMutableList();
            this.member_privileges = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilySubLevelReward build() {
            return new FamilySubLevelReward(Long.valueOf(this.sub_lv), Long.valueOf(this.sub_lv_score), this.family_big_medal, this.family_privileges, this.member_privileges, super.buildUnknownFields());
        }

        public Builder family_big_medal(String r1) {
            this.family_big_medal = r1;
            return this;
        }

        public Builder family_privileges(List<FamilyPrivilege> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_privileges = r1;
            return this;
        }

        public Builder member_privileges(List<GoodsSummary> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_privileges = r1;
            return this;
        }

        public Builder sub_lv(Long r3) {
            this.sub_lv = r3.longValue();
            return this;
        }

        public Builder sub_lv_score(Long r3) {
            this.sub_lv_score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilySubLevelReward> r0 = ProtoAdapter.newMessageAdapter(FamilySubLevelReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SUB_LV = 0L;
        DEFAULT_SUB_LV_SCORE = 0L;
    }

    public FamilySubLevelReward(Long r8, Long r9, String r10, List<FamilyPrivilege> r11, List<GoodsSummary> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FamilySubLevelReward(Long r2, Long r3, String r4, List<FamilyPrivilege> r5, List<GoodsSummary> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.sub_lv = r2;
        this.sub_lv_score = r3;
        this.family_big_medal = r4;
        this.family_privileges = Internal.immutableCopyOf("family_privileges", r5);
        this.member_privileges = Internal.immutableCopyOf("member_privileges", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilySubLevelReward) == true) goto L8;
        return false;
    L8:
        FamilySubLevelReward r6 = (FamilySubLevelReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.sub_lv, r6.sub_lv) == false) goto L21;
        if (Internal.equals(this.sub_lv_score, r6.sub_lv_score) == false) goto L21;
        if (Internal.equals(this.family_big_medal, r6.family_big_medal) == false) goto L21;
        if (this.family_privileges.equals(r6.family_privileges) == false) goto L21;
        if (this.member_privileges.equals(r6.member_privileges) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sub_lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sub_lv_score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.family_big_medal;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((r8 + r3) * 37) + this.family_privileges.hashCode()) * 37) + this.member_privileges.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sub_lv = this.sub_lv.longValue();
        r0.sub_lv_score = this.sub_lv_score.longValue();
        r0.family_big_medal = this.family_big_medal;
        r0.family_privileges = Internal.copyOf(this.family_privileges);
        r0.member_privileges = Internal.copyOf(this.member_privileges);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
