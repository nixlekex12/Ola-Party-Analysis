package net.ihago.room.api.bigemoji;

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
public final class GetTabListRes extends AndroidMessage<GetTabListRes, Builder> {
    public static final ProtoAdapter<GetTabListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTabListRes> CREATOR = null;
    public static final Long DEFAULT_CUR_SVR_TIME = null;
    public static final Boolean DEFAULT_NEW_GET = null;
    public static final Boolean DEFAULT_NEW_MATERIAL = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long cur_svr_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean new_get;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean new_material;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.bigemoji.TabInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<TabInfo> tabs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String version;

    public static final class Builder extends Message.Builder<GetTabListRes, Builder> {
        public long cur_svr_time;
        public boolean new_get;
        public boolean new_material;
        public Result result;
        public List<TabInfo> tabs;
        public String version;

        public Builder() {
            this.tabs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabListRes build() {
            return new GetTabListRes(this.result, this.version, Boolean.valueOf(this.new_material), Boolean.valueOf(this.new_get), this.tabs, Long.valueOf(this.cur_svr_time), super.buildUnknownFields());
        }

        public Builder cur_svr_time(Long r3) {
            this.cur_svr_time = r3.longValue();
            return this;
        }

        public Builder new_get(Boolean r1) {
            this.new_get = r1.booleanValue();
            return this;
        }

        public Builder new_material(Boolean r1) {
            this.new_material = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tabs(List<TabInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.tabs = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabListRes> r0 = ProtoAdapter.newMessageAdapter(GetTabListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEW_MATERIAL = r1;
        DEFAULT_NEW_GET = r1;
        DEFAULT_CUR_SVR_TIME = 0L;
    }

    public GetTabListRes(Result r9, String r10, Boolean r11, Boolean r12, List<TabInfo> r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTabListRes(Result r2, String r3, Boolean r4, Boolean r5, List<TabInfo> r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.version = r3;
        this.new_material = r4;
        this.new_get = r5;
        this.tabs = Internal.immutableCopyOf("tabs", r6);
        this.cur_svr_time = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabListRes) == true) goto L8;
        return false;
    L8:
        GetTabListRes r6 = (GetTabListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        if (Internal.equals(this.new_material, r6.new_material) == false) goto L23;
        if (Internal.equals(this.new_get, r6.new_get) == false) goto L23;
        if (this.tabs.equals(r6.tabs) == false) goto L23;
        if (Internal.equals(this.cur_svr_time, r6.cur_svr_time) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.new_material;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.new_get;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.tabs.hashCode()) * 37;
        Long r15 = this.cur_svr_time;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.version = this.version;
        r0.new_material = this.new_material.booleanValue();
        r0.new_get = this.new_get.booleanValue();
        r0.tabs = Internal.copyOf(this.tabs);
        r0.cur_svr_time = this.cur_svr_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
