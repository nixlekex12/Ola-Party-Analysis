package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserLevelNotify extends AndroidMessage<UserLevelNotify, Builder> {
    public static final ProtoAdapter<UserLevelNotify> ADAPTER = null;
    public static final Parcelable.Creator<UserLevelNotify> CREATOR = null;
    public static final NotifyUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.AddScoreForNew#ADAPTER", tag = 4)
    public final AddScoreForNew add_score_for_new;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.UpLevelInfo#ADAPTER", tag = 3)
    public final UpLevelInfo up_level_info;

    @WireField(adapter = "net.ihago.rec.srv.userlevel.NotifyUri#ADAPTER", tag = 2)
    public final NotifyUri uri;

    public static final class Builder extends Message.Builder<UserLevelNotify, Builder> {
        private int _uri_value;
        public AddScoreForNew add_score_for_new;
        public Header header;
        public UpLevelInfo up_level_info;
        public NotifyUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder add_score_for_new(AddScoreForNew r1) {
            this.add_score_for_new = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserLevelNotify build() {
            return new UserLevelNotify(this.header, this.uri, this._uri_value, this.up_level_info, this.add_score_for_new, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder up_level_info(UpLevelInfo r1) {
            this.up_level_info = r1;
            return this;
        }

        public Builder uri(NotifyUri r2) {
            this.uri = r2;
            if (r2 == NotifyUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<UserLevelNotify> r0 = ProtoAdapter.newMessageAdapter(UserLevelNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = NotifyUri.URI_NONE;
    }

    public UserLevelNotify(Header r8, NotifyUri r9, int r10, UpLevelInfo r11, AddScoreForNew r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UserLevelNotify(Header r2, NotifyUri r3, int r4, UpLevelInfo r5, AddScoreForNew r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.up_level_info = r5;
        this.add_score_for_new = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserLevelNotify) == true) goto L8;
        return false;
    L8:
        UserLevelNotify r6 = (UserLevelNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L21;
        if (Internal.equals(this.up_level_info, r6.up_level_info) == false) goto L21;
        if (Internal.equals(this.add_score_for_new, r6.add_score_for_new) == false) goto L21;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        NotifyUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        UpLevelInfo r9 = this.up_level_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        AddScoreForNew r12 = this.add_score_for_new;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.up_level_info = this.up_level_info;
        r0.add_score_for_new = this.add_score_for_new;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
