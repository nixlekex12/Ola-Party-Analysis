package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CoThemeEntranceConf extends AndroidMessage<CoThemeEntranceConf, Builder> {
    public static final ProtoAdapter<CoThemeEntranceConf> ADAPTER = null;
    public static final Parcelable.Creator<CoThemeEntranceConf> CREATOR = null;
    public static final Integer DEFAULT_ENTRANCE_PUB_SHOW_CNT_DAILY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer entrance_pub_show_cnt_daily;

    public static final class Builder extends Message.Builder<CoThemeEntranceConf, Builder> {
        public int entrance_pub_show_cnt_daily;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoThemeEntranceConf build() {
            return new CoThemeEntranceConf(Integer.valueOf(this.entrance_pub_show_cnt_daily), super.buildUnknownFields());
        }

        public Builder entrance_pub_show_cnt_daily(Integer r1) {
            this.entrance_pub_show_cnt_daily = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CoThemeEntranceConf> r0 = ProtoAdapter.newMessageAdapter(CoThemeEntranceConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENTRANCE_PUB_SHOW_CNT_DAILY = 0;
    }

    public CoThemeEntranceConf(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public CoThemeEntranceConf(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.entrance_pub_show_cnt_daily = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoThemeEntranceConf) == true) goto L8;
        return false;
    L8:
        CoThemeEntranceConf r6 = (CoThemeEntranceConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.entrance_pub_show_cnt_daily, r6.entrance_pub_show_cnt_daily) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.entrance_pub_show_cnt_daily;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.entrance_pub_show_cnt_daily = this.entrance_pub_show_cnt_daily.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
