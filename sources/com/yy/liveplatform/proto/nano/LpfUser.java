package com.yy.liveplatform.proto.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.f;
import com.google.protobuf.nano.g;
import com.google.protobuf.nano.h;
import com.google.protobuf.nano.k;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface LpfUser {

    public static final class GetUserInfoReq extends h {
        private static volatile GetUserInfoReq[] _emptyArray;
        public long[] uids;

        public GetUserInfoReq() {
            clear();
        }

        public static GetUserInfoReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetUserInfoReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetUserInfoReq parseFrom(a r1) throws IOException {
            return new GetUserInfoReq().mergeFrom(r1);
        }

        public static GetUserInfoReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetUserInfoReq) h.mergeFrom(new GetUserInfoReq(), r1);
        }

        public GetUserInfoReq clear() {
            this.uids = k.EMPTY_LONG_ARRAY;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long[] r1 = this.uids;
            if (r1 != null) goto L5;
            return r0;
        L5:
            if (r1.length <= 0) goto L14;
            int r2 = 0;
            int r3 = 0;
        L7:
            long[] r4 = this.uids;
            if (r2 >= r4.length) goto L11;
            r3 = r3 + CodedOutputByteBufferNano.computeInt64SizeNoTag(r4[r2]);
            r2 = r2 + 1;
            goto L7
        L11:
            return (r0 + r3) + (r4.length * 1);
        L14:
            return r0;
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetUserInfoReq mergeFrom(a r7) throws IOException {
        L2:
            int r0 = r7.readTag();
            if (r0 == 0) goto L36;
            if (r0 != 8) goto L7;
            int r1 = k.getRepeatedFieldArrayLength(r7, 8);
            long[] r2 = this.uids;
            if (r2 != null) goto L28;
            int r3 = 0;
        L29:
            int r4 = r1 + r3;
            long[] r5 = new long[r4];
            if (r3 == 0) goto L33;
            System.arraycopy(r2, 0, r5, 0, r3);
        L33:
            if (r3 >= (r4 - 1)) goto L35;
            r5[r3] = r7.readInt64();
            r7.readTag();
            r3 = r3 + 1;
            goto L33
        L35:
            r5[r3] = r7.readInt64();
            this.uids = r5;
            goto L2
        L28:
            r3 = r2.length;
            goto L29
        L7:
            if (r0 != 10) goto L9;
            int r6 = r7.pushLimit(r7.readRawVarint32());
            int r8 = r7.getPosition();
            int r9 = 0;
        L13:
            if (r7.getBytesUntilLimit() <= 0) goto L15;
            r7.readInt64();
            r9 = r9 + 1;
            goto L13
        L15:
            r7.rewindToPosition(r8);
            long[] r10 = this.uids;
            if (r10 != null) goto L18;
            int r11 = 0;
        L19:
            int r12 = r9 + r11;
            long[] r13 = new long[r12];
            if (r11 == 0) goto L22;
            System.arraycopy(r10, 0, r13, 0, r11);
        L22:
            if (r11 >= r12) goto L24;
            r13[r11] = r7.readInt64();
            r11 = r11 + 1;
            goto L22
        L24:
            this.uids = r13;
            r7.popLimit(r6);
            goto L2
        L18:
            r11 = r10.length;
            goto L19
        L9:
            if (k.parseUnknownField(r7, r0) == true) goto L2;
            return this;
        L36:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r5) throws IOException {
            long[] r0 = this.uids;
            if (r0 != null) goto L5;
        L10:
            super.writeTo(r5);
            return;
        L5:
            if (r0.length <= 0) goto L10;
            int r1 = 0;
        L7:
            long[] r2 = this.uids;
            if (r1 >= r2.length) goto L10;
            r5.writeInt64(1, r2[r1]);
            r1 = r1 + 1;
            goto L7
        }
    }

    public static final class GetUserInfoResp extends h {
        private static volatile GetUserInfoResp[] _emptyArray;
        public int code;
        public String message;
        public UserInfo[] userInfos;

        public GetUserInfoResp() {
            clear();
        }

        public static GetUserInfoResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new GetUserInfoResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static GetUserInfoResp parseFrom(a r1) throws IOException {
            return new GetUserInfoResp().mergeFrom(r1);
        }

        public static GetUserInfoResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (GetUserInfoResp) h.mergeFrom(new GetUserInfoResp(), r1);
        }

        public GetUserInfoResp clear() {
            this.code = 0;
            this.message = "";
            this.userInfos = UserInfo.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            UserInfo[] r2 = this.userInfos;
            if (r2 != null) goto L11;
        L19:
            return r0;
        L11:
            if (r2.length <= 0) goto L19;
            int r3 = 0;
        L13:
            UserInfo[] r4 = this.userInfos;
            if (r3 >= r4.length) goto L19;
            UserInfo r5 = r4[r3];
            if (r5 == null) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeMessageSize(3, r5);
        L18:
            r3 = r3 + 1;
            goto L13
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public GetUserInfoResp mergeFrom(a r6) throws IOException {
        L2:
            int r0 = r6.readTag();
            if (r0 == 0) goto L26;
            if (r0 != 8) goto L7;
            this.code = r6.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r6.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            int r1 = k.getRepeatedFieldArrayLength(r6, 26);
            UserInfo[] r2 = this.userInfos;
            if (r2 != null) goto L16;
            int r3 = 0;
        L17:
            int r4 = r1 + r3;
            UserInfo[] r5 = new UserInfo[r4];
            if (r3 == 0) goto L21;
            System.arraycopy(r2, 0, r5, 0, r3);
        L21:
            if (r3 >= (r4 - 1)) goto L23;
            UserInfo r7 = new UserInfo();
            r5[r3] = r7;
            r6.readMessage(r7);
            r6.readTag();
            r3 = r3 + 1;
            goto L21
        L23:
            UserInfo r8 = new UserInfo();
            r5[r3] = r8;
            r6.readMessage(r8);
            this.userInfos = r5;
            goto L2
        L16:
            r3 = r2.length;
            goto L17
        L11:
            if (k.parseUnknownField(r6, r0) == true) goto L2;
            return this;
        L26:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r4.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r4.writeString(2, this.message);
        L8:
            UserInfo[] r1 = this.userInfos;
            if (r1 != null) goto L11;
        L19:
            super.writeTo(r4);
            return;
        L11:
            if (r1.length <= 0) goto L19;
            int r2 = 0;
        L13:
            UserInfo[] r3 = this.userInfos;
            if (r2 >= r3.length) goto L19;
            UserInfo r5 = r3[r2];
            if (r5 == null) goto L18;
            r4.writeMessage(3, r5);
        L18:
            r2 = r2 + 1;
            goto L13
        }
    }

    public static final class LoginSuccessReq extends h {
        private static volatile LoginSuccessReq[] _emptyArray;
        public String avatarUrl;
        public long birthday;
        public String extend;
        public int gender;
        public String nickName;

        public LoginSuccessReq() {
            clear();
        }

        public static LoginSuccessReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LoginSuccessReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LoginSuccessReq parseFrom(a r1) throws IOException {
            return new LoginSuccessReq().mergeFrom(r1);
        }

        public static LoginSuccessReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LoginSuccessReq) h.mergeFrom(new LoginSuccessReq(), r1);
        }

        public LoginSuccessReq clear() {
            this.nickName = "";
            this.avatarUrl = "";
            this.gender = 0;
            this.birthday = 0;
            this.extend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            if (this.nickName.equals("") == true) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(1, this.nickName);
        L6:
            if (this.avatarUrl.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.avatarUrl);
        L8:
            int r1 = this.gender;
            if (r1 == 0) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(3, r1);
        L11:
            long r3 = this.birthday;
            if (r3 == 0) goto L15;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(4, r3);
        L15:
            if (this.extend.equals("") == false) goto L17;
            return r0;
        L17:
            return r0 + CodedOutputByteBufferNano.computeStringSize(5, this.extend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LoginSuccessReq mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L22;
            if (r0 != 10) goto L7;
            this.nickName = r3.readString();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.avatarUrl = r3.readString();
            goto L2
        L9:
            if (r0 != 24) goto L11;
            this.gender = r3.readInt32();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.birthday = r3.readInt64();
            goto L2
        L13:
            if (r0 != 42) goto L15;
            this.extend = r3.readString();
            goto L2
        L15:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            if (this.nickName.equals("") == true) goto L6;
            r7.writeString(1, this.nickName);
        L6:
            if (this.avatarUrl.equals("") == true) goto L8;
            r7.writeString(2, this.avatarUrl);
        L8:
            int r0 = this.gender;
            if (r0 == 0) goto L11;
            r7.writeInt32(3, r0);
        L11:
            long r2 = this.birthday;
            if (r2 == 0) goto L15;
            r7.writeInt64(4, r2);
        L15:
            if (this.extend.equals("") == true) goto L17;
            r7.writeString(5, this.extend);
        L17:
            super.writeTo(r7);
        }
    }

    public static final class LoginSuccessResp extends h {
        private static volatile LoginSuccessResp[] _emptyArray;
        public int code;
        public String message;
        public UserInfo userInfo;

        public LoginSuccessResp() {
            clear();
        }

        public static LoginSuccessResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new LoginSuccessResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static LoginSuccessResp parseFrom(a r1) throws IOException {
            return new LoginSuccessResp().mergeFrom(r1);
        }

        public static LoginSuccessResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (LoginSuccessResp) h.mergeFrom(new LoginSuccessResp(), r1);
        }

        public LoginSuccessResp clear() {
            this.code = 0;
            this.message = "";
            this.userInfo = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            UserInfo r2 = this.userInfo;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public LoginSuccessResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.userInfo != null) goto L16;
            this.userInfo = new UserInfo();
        L16:
            r3.readMessage(this.userInfo);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            UserInfo r1 = this.userInfo;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class UpdateUserInfoByPropsReq extends h {
        private static volatile UpdateUserInfoByPropsReq[] _emptyArray;
        public Map<String, String> props;

        public UpdateUserInfoByPropsReq() {
            clear();
        }

        public static UpdateUserInfoByPropsReq[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateUserInfoByPropsReq[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateUserInfoByPropsReq parseFrom(a r1) throws IOException {
            return new UpdateUserInfoByPropsReq().mergeFrom(r1);
        }

        public static UpdateUserInfoByPropsReq parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateUserInfoByPropsReq) h.mergeFrom(new UpdateUserInfoByPropsReq(), r1);
        }

        public UpdateUserInfoByPropsReq clear() {
            this.props = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            Map<String, String> r1 = this.props;
            if (r1 != null) goto L5;
            return r0;
        L5:
            return r0 + f.computeMapFieldSize(r1, 1, 9, 9);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateUserInfoByPropsReq mergeFrom(a r10) throws IOException {
            g.c r8 = g.getMapFactory();
        L3:
            int r0 = r10.readTag();
            if (r0 == 0) goto L11;
            if (r0 != 10) goto L8;
            this.props = f.mergeMapEntry(r10, this.props, r8, 9, 9, null, 10, 18);
            goto L3
        L8:
            if (k.parseUnknownField(r10, r0) == true) goto L3;
            return this;
        L11:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r4) throws IOException {
            Map<String, String> r0 = this.props;
            if (r0 == null) goto L5;
            f.serializeMapField(r4, r0, 1, 9, 9);
        L5:
            super.writeTo(r4);
        }
    }

    public static final class UpdateUserInfoResp extends h {
        private static volatile UpdateUserInfoResp[] _emptyArray;
        public int code;
        public String message;
        public UserInfo userInfo;

        public UpdateUserInfoResp() {
            clear();
        }

        public static UpdateUserInfoResp[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UpdateUserInfoResp[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UpdateUserInfoResp parseFrom(a r1) throws IOException {
            return new UpdateUserInfoResp().mergeFrom(r1);
        }

        public static UpdateUserInfoResp parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UpdateUserInfoResp) h.mergeFrom(new UpdateUserInfoResp(), r1);
        }

        public UpdateUserInfoResp clear() {
            this.code = 0;
            this.message = "";
            this.userInfo = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            int r1 = this.code;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(1, r1);
        L6:
            if (this.message.equals("") == true) goto L8;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.message);
        L8:
            UserInfo r2 = this.userInfo;
            if (r2 != null) goto L11;
            return r0;
        L11:
            return r0 + CodedOutputByteBufferNano.computeMessageSize(3, r2);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UpdateUserInfoResp mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            this.code = r3.readInt32();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.message = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            if (this.userInfo != null) goto L16;
            this.userInfo = new UserInfo();
        L16:
            r3.readMessage(this.userInfo);
            goto L2
        L11:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r3) throws IOException {
            int r0 = this.code;
            if (r0 == 0) goto L6;
            r3.writeInt32(1, r0);
        L6:
            if (this.message.equals("") == true) goto L8;
            r3.writeString(2, this.message);
        L8:
            UserInfo r1 = this.userInfo;
            if (r1 == null) goto L11;
            r3.writeMessage(3, r1);
        L11:
            super.writeTo(r3);
        }
    }

    public static final class UserInfo extends h {
        private static volatile UserInfo[] _emptyArray;
        public String avatarUrl;
        public long birthday;
        public String extend;
        public int gender;
        public String lpfExtend;
        public String nickName;
        public long uid;

        public UserInfo() {
            clear();
        }

        public static UserInfo[] emptyArray() {
            if (_emptyArray != null) goto L15;
            Object r0 = f.LAZY_INIT_LOCK;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (_emptyArray != null) goto L9;
            _emptyArray = new UserInfo[0];     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L15:
            return _emptyArray;
        }

        public static UserInfo parseFrom(a r1) throws IOException {
            return new UserInfo().mergeFrom(r1);
        }

        public static UserInfo parseFrom(byte[] r1) throws InvalidProtocolBufferNanoException {
            return (UserInfo) h.mergeFrom(new UserInfo(), r1);
        }

        public UserInfo clear() {
            this.uid = 0;
            this.nickName = "";
            this.avatarUrl = "";
            this.gender = 0;
            this.birthday = 0;
            this.extend = "";
            this.lpfExtend = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.h
        protected int computeSerializedSize() {
            int r0 = super.computeSerializedSize();
            long r1 = this.uid;
            if (r1 == 0) goto L6;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(1, r1);
        L6:
            if (this.nickName.equals("") == true) goto L9;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(2, this.nickName);
        L9:
            if (this.avatarUrl.equals("") == true) goto L11;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(3, this.avatarUrl);
        L11:
            int r2 = this.gender;
            if (r2 == 0) goto L14;
            r0 = r0 + CodedOutputByteBufferNano.computeInt32Size(4, r2);
        L14:
            long r5 = this.birthday;
            if (r5 == 0) goto L18;
            r0 = r0 + CodedOutputByteBufferNano.computeInt64Size(5, r5);
        L18:
            if (this.extend.equals("") == true) goto L21;
            r0 = r0 + CodedOutputByteBufferNano.computeStringSize(6, this.extend);
        L21:
            if (this.lpfExtend.equals("") == false) goto L23;
            return r0;
        L23:
            return r0 + CodedOutputByteBufferNano.computeStringSize(7, this.lpfExtend);
        }

        @Override // com.google.protobuf.nano.h
        public /* bridge */ /* synthetic */ h mergeFrom(a r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.nano.h
        public UserInfo mergeFrom(a r3) throws IOException {
        L2:
            int r0 = r3.readTag();
            if (r0 == 0) goto L28;
            if (r0 != 8) goto L7;
            this.uid = r3.readInt64();
            goto L2
        L7:
            if (r0 != 18) goto L9;
            this.nickName = r3.readString();
            goto L2
        L9:
            if (r0 != 26) goto L11;
            this.avatarUrl = r3.readString();
            goto L2
        L11:
            if (r0 != 32) goto L13;
            this.gender = r3.readInt32();
            goto L2
        L13:
            if (r0 != 40) goto L15;
            this.birthday = r3.readInt64();
            goto L2
        L15:
            if (r0 != 50) goto L17;
            this.extend = r3.readString();
            goto L2
        L17:
            if (r0 != 58) goto L19;
            this.lpfExtend = r3.readString();
            goto L2
        L19:
            if (k.parseUnknownField(r3, r0) == true) goto L2;
            return this;
        L28:
            return this;
        }

        @Override // com.google.protobuf.nano.h
        public void writeTo(CodedOutputByteBufferNano r7) throws IOException {
            long r0 = this.uid;
            if (r0 == 0) goto L6;
            r7.writeInt64(1, r0);
        L6:
            if (this.nickName.equals("") == true) goto L9;
            r7.writeString(2, this.nickName);
        L9:
            if (this.avatarUrl.equals("") == true) goto L11;
            r7.writeString(3, this.avatarUrl);
        L11:
            int r1 = this.gender;
            if (r1 == 0) goto L14;
            r7.writeInt32(4, r1);
        L14:
            long r4 = this.birthday;
            if (r4 == 0) goto L18;
            r7.writeInt64(5, r4);
        L18:
            if (this.extend.equals("") == true) goto L21;
            r7.writeString(6, this.extend);
        L21:
            if (this.lpfExtend.equals("") == true) goto L23;
            r7.writeString(7, this.lpfExtend);
        L23:
            super.writeTo(r7);
        }
    }
}
