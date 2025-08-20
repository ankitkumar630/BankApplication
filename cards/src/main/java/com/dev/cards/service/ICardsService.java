package com.dev.cards.service;

import com.dev.cards.DTO.CardsDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

public interface ICardsService {
    boolean deleteCards(String mobileNumber);

    boolean updateCards(CardsDto cardsDto);

    CardsDto fetchCard(String mobileNumber);

    void createCard(String mobileNumber);
}
