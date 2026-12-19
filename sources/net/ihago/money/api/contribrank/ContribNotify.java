package net.ihago.money.api.contribrank;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ContribNotify extends AndroidMessage<ContribNotify, Builder> {
    public static final ProtoAdapter<ContribNotify> ADAPTER = null;
    public static final Parcelable.Creator<ContribNotify> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.contribrank.DayContribNotify#ADAPTER", tag = 12)
    public final DayContribNotify day_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.contribrank.TopUsersUpdatedNotify#ADAPTER", tag = 11)
    public final TopUsersUpdatedNotify top_updated_notify;

    @WireField(adapter = "net.ihago.money.api.contribrank.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "net.ihago.money.api.contribrank.WeekContribNotify#ADAPTER", tag = 10)
    public final WeekContribNotify week_notify;

    public static final class Builder extends Message.Builder<ContribNotify, Builder> {
        private int _uri_value;
        public DayContribNotify day_notify;
        public Header header;
        public TopUsersUpdatedNotify top_updated_notify;
        public Uri uri;
        public WeekContribNotify week_notify;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ContribNotify build() {
            return new ContribNotify(this.header, this.uri, this._uri_value, this.week_notify, this.top_updated_notify, this.day_notify, super.buildUnknownFields());
        }

        public Builder day_notify(DayContribNotify r1) {
            this.day_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder top_updated_notify(TopUsersUpdatedNotify r1) {
            this.top_updated_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder week_notify(WeekContribNotify r1) {
            this.week_notify = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ContribNotify> r0 = ProtoAdapter.newMessageAdapter(ContribNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.UriNone;
    }

    public ContribNotify(Header r9, Uri r10, int r11, WeekContribNotify r12, TopUsersUpdatedNotify r13, DayContribNotify r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ContribNotify(Header r2, Uri r3, int r4, WeekContribNotify r5, TopUsersUpdatedNotify r6, DayContribNotify r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.week_notify = r5;
        this.top_updated_notify = r6;
        this.day_notify = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ContribNotify) == true) goto L8;
        return false;
    L8:
        ContribNotify r6 = (ContribNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (Internal.equals(this.week_notify, r6.week_notify) == false) goto L23;
        if (Internal.equals(this.top_updated_notify, r6.top_updated_notify) == false) goto L23;
        if (Internal.equals(this.day_notify, r6.day_notify) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        WeekContribNotify r9 = this.week_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        TopUsersUpdatedNotify r12 = this.top_updated_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        DayContribNotify r15 = this.day_notify;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.week_notify = this.week_notify;
        r0.top_updated_notify = this.top_updated_notify;
        r0.day_notify = this.day_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
