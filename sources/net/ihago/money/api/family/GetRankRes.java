package net.ihago.money.api.family;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRankRes extends AndroidMessage<GetRankRes, Builder> {
    public static final ProtoAdapter<GetRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRankRes> CREATOR = null;
    public static final Boolean DEFAULT_NEW_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> day_rank_keys;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean new_version;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> season_rank_keys;

    public static final class Builder extends Message.Builder<GetRankRes, Builder> {
        public CInfo cinfo;
        public List<String> day_rank_keys;
        public boolean new_version;
        public Result result;
        public List<String> season_rank_keys;

        public Builder() {
            this.day_rank_keys = Internal.newMutableList();
            this.season_rank_keys = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRankRes build() {
            return new GetRankRes(this.result, Boolean.valueOf(this.new_version), this.cinfo, this.day_rank_keys, this.season_rank_keys, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder day_rank_keys(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.day_rank_keys = r1;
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

        public Builder season_rank_keys(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.season_rank_keys = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRankRes> r0 = ProtoAdapter.newMessageAdapter(GetRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_VERSION = Boolean.FALSE;
    }

    public GetRankRes(Result r8, Boolean r9, CInfo r10, List<String> r11, List<String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetRankRes(Result r2, Boolean r3, CInfo r4, List<String> r5, List<String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.new_version = r3;
        this.cinfo = r4;
        this.day_rank_keys = Internal.immutableCopyOf("day_rank_keys", r5);
        this.season_rank_keys = Internal.immutableCopyOf("season_rank_keys", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRankRes) == true) goto L8;
        return false;
    L8:
        GetRankRes r6 = (GetRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.new_version, r6.new_version) == false) goto L21;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L21;
        if (this.day_rank_keys.equals(r6.day_rank_keys) == false) goto L21;
        if (this.season_rank_keys.equals(r6.season_rank_keys) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.new_version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CInfo r9 = this.cinfo;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((r8 + r3) * 37) + this.day_rank_keys.hashCode()) * 37) + this.season_rank_keys.hashCode();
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
        r0.result = this.result;
        r0.new_version = this.new_version.booleanValue();
        r0.cinfo = this.cinfo;
        r0.day_rank_keys = Internal.copyOf(this.day_rank_keys);
        r0.season_rank_keys = Internal.copyOf(this.season_rank_keys);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
