package net.ihago.rec.srv.home;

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
public final class GetHomePageRes extends AndroidMessage<GetHomePageRes, Builder> {
    public static final ProtoAdapter<GetHomePageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetHomePageRes> CREATOR = null;
    public static final Integer DEFAULT_GAMEGROUP = null;
    public static final String DEFAULT_GAMELANG = "";
    public static final Long DEFAULT_GVER = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.GameItemStatic#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<GameItemStatic> GStatics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long GVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer GameGroup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String GameLang;

    @WireField(adapter = "net.ihago.rec.srv.home.TabStatic#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<TabStatic> TStatics;

    @WireField(adapter = "net.ihago.rec.srv.home.Tab#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<Tab> Tabs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String Token;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetHomePageRes, Builder> {
        public List<GameItemStatic> GStatics;
        public long GVer;
        public int GameGroup;
        public String GameLang;
        public List<TabStatic> TStatics;
        public List<Tab> Tabs;
        public String Token;
        public Result result;

        public Builder() {
            this.GStatics = Internal.newMutableList();
            this.TStatics = Internal.newMutableList();
            this.Tabs = Internal.newMutableList();
        }

        public Builder GStatics(List<GameItemStatic> r1) {
            Internal.checkElementsNotNull(r1);
            this.GStatics = r1;
            return this;
        }

        public Builder GVer(Long r3) {
            this.GVer = r3.longValue();
            return this;
        }

        public Builder GameGroup(Integer r1) {
            this.GameGroup = r1.intValue();
            return this;
        }

        public Builder GameLang(String r1) {
            this.GameLang = r1;
            return this;
        }

        public Builder TStatics(List<TabStatic> r1) {
            Internal.checkElementsNotNull(r1);
            this.TStatics = r1;
            return this;
        }

        public Builder Tabs(List<Tab> r1) {
            Internal.checkElementsNotNull(r1);
            this.Tabs = r1;
            return this;
        }

        public Builder Token(String r1) {
            this.Token = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomePageRes build() {
            return new GetHomePageRes(this.result, Long.valueOf(this.GVer), this.GStatics, this.TStatics, this.Tabs, this.Token, this.GameLang, Integer.valueOf(this.GameGroup), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomePageRes> r0 = ProtoAdapter.newMessageAdapter(GetHomePageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GVER = 0L;
        DEFAULT_GAMEGROUP = 0;
    }

    public GetHomePageRes(Result r11, Long r12, List<GameItemStatic> r13, List<TabStatic> r14, List<Tab> r15, String r16, String r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetHomePageRes(Result r2, Long r3, List<GameItemStatic> r4, List<TabStatic> r5, List<Tab> r6, String r7, String r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.GVer = r3;
        this.GStatics = Internal.immutableCopyOf("GStatics", r4);
        this.TStatics = Internal.immutableCopyOf("TStatics", r5);
        this.Tabs = Internal.immutableCopyOf("Tabs", r6);
        this.Token = r7;
        this.GameLang = r8;
        this.GameGroup = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomePageRes) == true) goto L8;
        return false;
    L8:
        GetHomePageRes r6 = (GetHomePageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.GVer, r6.GVer) == false) goto L27;
        if (this.GStatics.equals(r6.GStatics) == false) goto L27;
        if (this.TStatics.equals(r6.TStatics) == false) goto L27;
        if (this.Tabs.equals(r6.Tabs) == false) goto L27;
        if (Internal.equals(this.Token, r6.Token) == false) goto L27;
        if (Internal.equals(this.GameLang, r6.GameLang) == false) goto L27;
        if (Internal.equals(this.GameGroup, r6.GameGroup) == false) goto L27;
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
        Long r6 = this.GVer;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((((r5 + r7) * 37) + this.GStatics.hashCode()) * 37) + this.TStatics.hashCode()) * 37) + this.Tabs.hashCode()) * 37;
        String r9 = this.Token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.GameLang;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.GameGroup;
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
        r0.GVer = this.GVer.longValue();
        r0.GStatics = Internal.copyOf(this.GStatics);
        r0.TStatics = Internal.copyOf(this.TStatics);
        r0.Tabs = Internal.copyOf(this.Tabs);
        r0.Token = this.Token;
        r0.GameLang = this.GameLang;
        r0.GameGroup = this.GameGroup.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
