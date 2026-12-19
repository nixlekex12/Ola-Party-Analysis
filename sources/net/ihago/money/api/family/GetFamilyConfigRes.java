package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyConfigRes extends AndroidMessage<GetFamilyConfigRes, Builder> {
    public static final ProtoAdapter<GetFamilyConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_NEW_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLevelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<FamilyLevelConfig> family_level_confs;

    @WireField(adapter = "net.ihago.money.api.family.MemberLabel#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<MemberLabel> member_labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean new_version;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFamilyConfigRes, Builder> {
        public List<FamilyLevelConfig> family_level_confs;
        public List<MemberLabel> member_labels;
        public boolean new_version;
        public Result result;

        public Builder() {
            this.family_level_confs = Internal.newMutableList();
            this.member_labels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyConfigRes build() {
            return new GetFamilyConfigRes(this.result, Boolean.valueOf(this.new_version), this.family_level_confs, this.member_labels, super.buildUnknownFields());
        }

        public Builder family_level_confs(List<FamilyLevelConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_level_confs = r1;
            return this;
        }

        public Builder member_labels(List<MemberLabel> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_labels = r1;
            return this;
        }

        public Builder new_version(Boolean r1) {
            this.new_version = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_VERSION = Boolean.FALSE;
    }

    public GetFamilyConfigRes(Result r7, Boolean r8, List<FamilyLevelConfig> r9, List<MemberLabel> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetFamilyConfigRes(Result r2, Boolean r3, List<FamilyLevelConfig> r4, List<MemberLabel> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.new_version = r3;
        this.family_level_confs = Internal.immutableCopyOf("family_level_confs", r4);
        this.member_labels = Internal.immutableCopyOf("member_labels", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyConfigRes) == true) goto L8;
        return false;
    L8:
        GetFamilyConfigRes r6 = (GetFamilyConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.new_version, r6.new_version) == false) goto L19;
        if (this.family_level_confs.equals(r6.family_level_confs) == false) goto L19;
        if (this.member_labels.equals(r6.member_labels) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.new_version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.family_level_confs.hashCode()) * 37) + this.member_labels.hashCode();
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
        r0.result = this.result;
        r0.new_version = this.new_version.booleanValue();
        r0.family_level_confs = Internal.copyOf(this.family_level_confs);
        r0.member_labels = Internal.copyOf(this.member_labels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
