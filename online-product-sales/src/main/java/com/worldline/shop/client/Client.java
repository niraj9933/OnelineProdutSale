package com.worldline.shop.client;

public sealed interface Client permits IndividualClient, ProfessionalClient {

String id();
}
