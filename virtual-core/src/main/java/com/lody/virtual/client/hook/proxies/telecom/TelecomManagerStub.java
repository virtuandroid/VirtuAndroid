package com.lody.virtual.client.hook.proxies.telecom;

import android.content.Context;

import com.lody.virtual.client.hook.base.BinderInvocationProxy;
import com.lody.virtual.client.hook.base.ReplaceCallingPkgMethodProxy;

import mirror.android.telecom.ITelecomService;


public class TelecomManagerStub extends BinderInvocationProxy {
    public TelecomManagerStub() {
        super(ITelecomService.Stub.asInterface, Context.TELECOM_SERVICE);
    }

    @Override
    protected void onBindMethods() {
        super.onBindMethods();
        addMethodProxy(new ReplaceCallingPkgMethodProxy("clearAccounts"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("showInCallScreen"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getDefaultOutgoingPhoneAccount"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getUserSelectedOutgoingPhoneAccount"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getCallCapablePhoneAccounts"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getSelfManagedPhoneAccounts"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getOwnSelfManagedPhoneAccounts"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getPhoneAccountsSupportingScheme"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getPhoneAccount"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getRegisteredPhoneAccounts"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getSimCallManager"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getSimCallManagerForUser"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("registerPhoneAccount"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("unregisterPhoneAccount"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isVoiceMailNumber"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getVoiceMailNumber"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getLine1Number"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getDefaultDialerPackage"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getSystemDialerPackage"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("silenceRinger"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isInCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("hasManageOngoingCallsPermission"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isInManagedCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isInExternalCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isRinging"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getCallStateUsingPackage"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("endCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("acceptRingingCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("acceptRingingCallWithVideoState"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("cancelMissedCallsNotification"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("handlePinMmi"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("handlePinMmiForPhoneAccount"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getAdnUriForPhoneAccount"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isTtySupported"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getCurrentTtyMode"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("addNewIncomingCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("addNewIncomingConference"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("startConference"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("placeCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isIncomingCallPermitted"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isOutgoingCallPermitted"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("acceptHandover"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isInSelfManagedCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("addCall"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("hasForegroundServiceDelegation"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getCallConnectedIndicatorPreference"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("setCallConnectedIndicatorPreference"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getVoipCallLogIntegrationStatus"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("setVoipCallLogIntegrationEnabled"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isOemCallScreeningServiceAvailable"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isOemCallScreeningServiceEnabled"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("setOemCallScreeningServiceEnabled"));
    }
}
