package com.example.banking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.banking.dto.AccountDto;
import com.example.banking.service.AccountService;

@Controller
public class AccountViewController {

    private final AccountService accountService;

    public AccountViewController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("accounts", accountService.getAllAccounts());
        return "index";
    }

    @GetMapping("/ui/accounts")
    public String redirectUiAccounts() {
        return "redirect:/";
    }

    @PostMapping("/ui/accounts")
    public String createAccount(
            @RequestParam String accountHolderName,
            @RequestParam(defaultValue = "0.0") double balance,
            RedirectAttributes redirectAttributes) {
        try {
            if (accountHolderName == null || accountHolderName.isBlank()) {
                redirectAttributes.addFlashAttribute("errorMessage", "Account holder name is required.");
                return "redirect:/";
            }
            if (balance < 0) {
                redirectAttributes.addFlashAttribute("errorMessage", "Initial balance cannot be negative.");
                return "redirect:/";
            }
            accountService.createAccount(new AccountDto(null, accountHolderName.trim(), balance));
            redirectAttributes.addFlashAttribute("successMessage", "Account created successfully.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", getReadableMessage(ex, "Could not create account."));
        }
        return "redirect:/";
    }

    @PostMapping("/ui/accounts/deposit")
    public String deposit(
            @RequestParam Long id,
            @RequestParam Double amount,
            RedirectAttributes redirectAttributes) {
        try {
            if (amount == null || amount <= 0) {
                redirectAttributes.addFlashAttribute("errorMessage", "Deposit amount must be greater than 0.");
                return "redirect:/";
            }
            accountService.deposit(id, amount);
            redirectAttributes.addFlashAttribute("successMessage", "Deposit completed successfully.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", getReadableMessage(ex, "Deposit failed."));
        }
        return "redirect:/";
    }

    @PostMapping("/ui/accounts/withdraw")
    public String withdraw(
            @RequestParam Long id,
            @RequestParam Double amount,
            RedirectAttributes redirectAttributes) {
        try {
            if (amount == null || amount <= 0) {
                redirectAttributes.addFlashAttribute("errorMessage", "Withdrawal amount must be greater than 0.");
                return "redirect:/";
            }
            accountService.withdraw(id, amount);
            redirectAttributes.addFlashAttribute("successMessage", "Withdrawal completed successfully.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", getReadableMessage(ex, "Withdrawal failed."));
        }
        return "redirect:/";
    }

    @PostMapping("/ui/accounts/{id}/delete")
    public String deleteAccount(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            accountService.deleteAccount(id);
            redirectAttributes.addFlashAttribute("successMessage", "Account deleted successfully.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", getReadableMessage(ex, "Could not delete account."));
        }
        return "redirect:/";
    }

    @ExceptionHandler(Exception.class)
    public String handleUnexpectedError(Exception ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute(
                "errorMessage",
                getReadableMessage(ex, "Invalid input or unexpected error occurred."));
        return "redirect:/";
    }

    private String getReadableMessage(Exception ex, String fallback) {
        return (ex.getMessage() != null && !ex.getMessage().isBlank()) ? ex.getMessage() : fallback;
    }
}