package net.ihago.channel.srv.themeroom;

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
public final class GetThemeCntsRes extends AndroidMessage<GetThemeCntsRes, Builder> {
    public static final ProtoAdapter<GetThemeCntsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetThemeCntsRes> CREATOR = null;
    public static final Long DEFAULT_CNT_ADD_LAST_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long cnt_add_last_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> left_counts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeCntInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<ThemeCntInfo> theme_cnt_infos;

    public static final class Builder extends Message.Builder<GetThemeCntsRes, Builder> {
        public long cnt_add_last_time;
        public List<Long> left_counts;
        public Result result;
        public List<ThemeCntInfo> theme_cnt_infos;

        public Builder() {
            this.left_counts = Internal.newMutableList();
            this.theme_cnt_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetThemeCntsRes build() {
            return new GetThemeCntsRes(this.result, this.left_counts, Long.valueOf(this.cnt_add_last_time), this.theme_cnt_infos, super.buildUnknownFields());
        }

        public Builder cnt_add_last_time(Long r3) {
            this.cnt_add_last_time = r3.longValue();
            return this;
        }

        public Builder left_counts(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.left_counts = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_cnt_infos(List<ThemeCntInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_cnt_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetThemeCntsRes> r0 = ProtoAdapter.newMessageAdapter(GetThemeCntsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CNT_ADD_LAST_TIME = 0L;
    }

    public GetThemeCntsRes(Result r7, List<Long> r8, Long r9, List<ThemeCntInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetThemeCntsRes(Result r2, List<Long> r3, Long r4, List<ThemeCntInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.left_counts = Internal.immutableCopyOf("left_counts", r3);
        this.cnt_add_last_time = r4;
        this.theme_cnt_infos = Internal.immutableCopyOf("theme_cnt_infos", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetThemeCntsRes) == true) goto L8;
        return false;
    L8:
        GetThemeCntsRes r6 = (GetThemeCntsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.left_counts.equals(r6.left_counts) == false) goto L19;
        if (Internal.equals(this.cnt_add_last_time, r6.cnt_add_last_time) == false) goto L19;
        if (this.theme_cnt_infos.equals(r6.theme_cnt_infos) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.left_counts.hashCode()) * 37;
        Long r6 = this.cnt_add_last_time;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.theme_cnt_infos.hashCode();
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
        r0.left_counts = Internal.copyOf(this.left_counts);
        r0.cnt_add_last_time = this.cnt_add_last_time.longValue();
        r0.theme_cnt_infos = Internal.copyOf(this.theme_cnt_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
